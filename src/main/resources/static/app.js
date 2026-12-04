const $ = id => document.getElementById(id);
const api = '/api/v1/produtos';
const productFields = [
  ['numeroSerie', 'Número de série', 'text', 50], ['modelo', 'Modelo', 'text', 100],
  ['linhaProducao', 'Linha de produção', 'text', 100], ['dataFabricacao', 'Data de fabricação', 'date']
];
const documentFields = [
  ['titulo', 'Título', 'text', 150], ['tipo', 'Tipo', 'text', 30],
  ['versao', 'Versão', 'text', 20], ['urlArquivo', 'URL do arquivo', 'url', 255]
];
let product;
let action;
let historyItems = [];
try {
  const saved = JSON.parse(localStorage.getItem('acervo.recentes') || '[]');
  historyItems = saved.filter(item => typeof item?.numeroSerie === 'string' && typeof item.modelo === 'string').slice(0, 6);
} catch {}
const node = (tag, value) => {
  const el = document.createElement(tag);
  el.textContent = value;
  return el;
};
function button(label, handler) {
  const el = node('button', label);
  el.type = 'button';
  el.onclick = handler;
  return el;
}
function list(id, values, empty, row) {
  const parent = $(id);
  parent.replaceChildren();
  if (!values.length) {
    const note = node('p', empty);
    note.className = 'empty';
    parent.append(note);
  }
  for (const value of values) {
    const entry = node('div', '');
    entry.className = 'row';
    entry.append(...row(value));
    parent.append(entry);
  }
}
function historyView() {
  list('history', historyItems, 'Os produtos que você consultar aparecerão aqui.', item => [
    node('strong', item.modelo), node('span', item.numeroSerie), button('Abrir ficha', () => search(item.numeroSerie))
  ]);
}
function httpUrl(value) {
  try { return ['https:', 'http:'].includes(new URL(value).protocol); } catch { return false; }
}
function view(data, oldSerial) {
  product = data;
  $('serial').value = data.numeroSerie;
  $('model').textContent = data.modelo;
  $('details').replaceChildren();
  for (const [key, label] of productFields.filter(([key]) => key !== 'modelo')) {
    const group = node('div', '');
    const value = key === 'dataFabricacao' && data[key] ? data[key].split('-').reverse().join('/') : data[key];
    group.append(node('dt', label), node('dd', value));
    $('details').append(group);
  }
  list('docs', data.documentoTecnicos || [], 'Nenhum documento vinculado.', doc => {
    const title = node(httpUrl(doc.urlArquivo) ? 'a' : 'strong', doc.titulo);
    if (title.tagName === 'A') Object.assign(title, {href:doc.urlArquivo, target:'_blank', rel:'noopener noreferrer'});
    return [title, node('span', doc.tipo + ' · v' + doc.versao), button('Excluir', () => removeDocument(doc))];
  });
  list('certs', data.certificados || [], 'Nenhum certificado registrado.', cert => [
    node('strong', cert.numeroEmissao), node('span', cert.orgaoEmissor)
  ]);
  $('record').hidden = false;
  historyItems = [{numeroSerie:data.numeroSerie, modelo:data.modelo}, ...historyItems.filter(i => i.numeroSerie !== data.numeroSerie && i.numeroSerie !== oldSerial)].slice(0, 6);
  try { localStorage.setItem('acervo.recentes', JSON.stringify(historyItems)); } catch {}
  historyView();
}
async function request(path, method = 'GET', body) {
  const res = await fetch(api + path, {method, headers:body ? {'Content-Type':'application/json'} : {}, body:body && JSON.stringify(body)});
  if (!res.ok) {
    const errors = {404:'Registro não encontrado.', 409:'Já existe um registro com esses dados.', 400:'Confira os dados informados.'};
    throw new Error(errors[res.status] || 'A API não concluiu a operação (HTTP ' + res.status + ').');
  }
  return res.status === 204 ? null : res.json();
}
function serialPath(serial) { return '/' + encodeURIComponent(serial); }
let busy = false;
async function run(task, output) {
  if (busy) return;
  busy = true;
  document.querySelectorAll('button').forEach(el => el.disabled = true);
  try { await task(); } catch (e) { $(output).textContent = e instanceof TypeError ? 'Falha de conexão com a API.' : e.message; }
  finally { busy = false; document.querySelectorAll('button').forEach(el => el.disabled = false); }
}
function search(serial) {
  if (!serial.trim()) { $('serial').focus(); return; }
  run(async () => {
    $('record').hidden = true;
    $('status').textContent = 'Consultando…';
    view(await request(serialPath(serial.trim())));
    $('status').textContent = 'Ficha carregada.';
  }, 'status');
}
function edit(mode) {
  action = mode;
  $('dialogTitle').textContent = {create:'Cadastrar produto', update:'Editar produto', attach:'Vincular documento'}[mode];
  $('fields').replaceChildren();
  $('problem').textContent = '';
  for (const [key, label, type, max] of mode === 'attach' ? documentFields : productFields) {
    const field = document.createElement('input');
    Object.assign(field, {name:key, id:'field-' + key, type, required:true, value:mode === 'update' ? product[key] : ''});
    if (max) field.maxLength = max;
    if (type === 'url') field.pattern = 'https?://.+';
    if (type === 'text') field.pattern = '.*\\S.*';
    const caption = node('label', label);
    caption.htmlFor = field.id;
    $('fields').append(caption, field);
  }
  $('editor').showModal();
  $('fields').querySelector('input').focus();
}
$('search').onsubmit = e => { e.preventDefault(); search($('serial').value); };
$('new').onclick = () => edit('create');
$('edit').onclick = () => edit('update');
$('attach').onclick = () => edit('attach');
$('cancel').onclick = () => $('editor').close();
$('editor').oncancel = e => { if (busy) e.preventDefault(); };
$('entry').onsubmit = e => {
  e.preventDefault();
  run(async () => {
    $('problem').textContent = '';
    const body = Object.fromEntries([...new FormData(e.target)].map(([k,v]) => [k, v.trim()]));
    const path = action === 'create' ? '' : serialPath(product.numeroSerie);
    const previous = action === 'update' ? product.numeroSerie : undefined;
    const data = await request(action === 'attach' ? path + '/documentos' : path, action === 'update' ? 'PUT' : 'POST', body);
    view(data, previous);
    $('editor').close();
    $('status').textContent = action === 'attach' ? 'Documento vinculado.' : 'Produto salvo.';
  }, 'problem');
};
function removeDocument(doc) {
  if (!confirm('Excluir o documento “' + doc.titulo + '” deste produto?')) return;
  run(async () => {
    await request(serialPath(product.numeroSerie) + '/documentos/' + doc.id, 'DELETE');
    view({...product, documentoTecnicos:product.documentoTecnicos.filter(item => item.id !== doc.id)});
    $('status').textContent = 'Documento excluído.';
  }, 'status');
}
historyView();
