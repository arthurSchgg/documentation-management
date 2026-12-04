import * as THREE from './vendor/three.module.min.js';

const mount = document.querySelector('#drawing');
function drawAssembly() {
  const renderer = new THREE.WebGLRenderer({ antialias: true, alpha: true });
  renderer.setPixelRatio(Math.min(devicePixelRatio, 2));
  const scene = new THREE.Scene();
  const camera = new THREE.OrthographicCamera();
  camera.position.set(6, 5, 10);
  camera.lookAt(0, 0, 0);
  const assembly = new THREE.Group();
  assembly.rotation.z = -1.18;
  scene.add(assembly, new THREE.HemisphereLight(0xffffed, 0x819582, 2));
  const sun = new THREE.DirectionalLight(0xffffff, 2.5);
  sun.position.set(-3, 6, 7);
  scene.add(sun);
  const ink = new THREE.LineBasicMaterial({ color: 0x284936 });

  // Closed axial profiles describe the shaft, bearing races and retaining washer.
  function turnedPart(y, profile, color) {
    const points = [...profile, profile[0]].map(([radius, height]) => new THREE.Vector2(radius, height));
    const geometry = new THREE.LatheGeometry(points, 80);
    const mesh = new THREE.Mesh(geometry, new THREE.MeshStandardMaterial({
      color, roughness: 0.6, metalness: 0.18, side: THREE.DoubleSide
    }));
    mesh.position.y = y;
    assembly.add(mesh);
    for (const [radius, height] of profile) {
      if (!radius) continue;
      const ring = Array.from({ length: 80 }, (_, i) => {
        const angle = 2 * Math.PI * i / 80;
        return new THREE.Vector3(radius * Math.cos(angle), height, radius * Math.sin(angle));
      });
      mesh.add(new THREE.LineLoop(new THREE.BufferGeometry().setFromPoints(ring), ink));
    }
  }
  turnedPart(-2.15, [[0,-.62],[.32,-.62],[.32,-.25],[.54,-.25],[.54,.35],[.29,.35],[.29,.68],[0,.68]], 0x90ab86);
  turnedPart(-.87, [[.45,-.25],[1.12,-.25],[1.2,-.17],[1.2,.18],[1.12,.25],[.9,.25],[.9,.12],[.45,.12]], 0x809981);
  for (let i = 0; i < 12; i++) {
    const angle = i * Math.PI / 6;
    const ball = new THREE.Mesh(new THREE.SphereGeometry(.208, 24, 16), new THREE.MeshStandardMaterial({color:0xa4b694, metalness:.45, roughness:.29}));
    ball.position.set(.87 * Math.cos(angle), .18, .87 * Math.sin(angle));
    assembly.add(ball);
  }
  turnedPart(1.16, [[.8,-.2],[1.14,-.2],[1.2,-.14],[1.2,.18],[1.14,.24],[.8,.24]], 0xbcccaa);
  turnedPart(2.22, [[.48,-.075],[.87,-.075],[.87,.075],[.48,.075]], 0x91a97b);
  const axis = new THREE.Line(new THREE.BufferGeometry().setFromPoints([new THREE.Vector3(0,-3.2,0),new THREE.Vector3(0,3.1,0)]), new THREE.LineDashedMaterial({color:0x62785c,dashSize:.13,gapSize:.09}));
  axis.computeLineDistances();
  assembly.add(axis);
  function render() {
    const {width, height} = mount.getBoundingClientRect();
    const halfHeight = Math.max(2.02, 3.3 * height / width);
    const halfWidth = halfHeight * width / height;
    Object.assign(camera, {left:-halfWidth, right:halfWidth, top:halfHeight, bottom:-halfHeight, near:.1, far:50});
    camera.updateProjectionMatrix();
    renderer.setSize(width, height, false);
    renderer.render(scene, camera);
  }
  mount.append(renderer.domElement);
  render();
  mount.style.backgroundImage = 'none';
  new ResizeObserver(render).observe(mount);
  if (!matchMedia('(prefers-reduced-motion: reduce)').matches) {
    mount.addEventListener('pointermove', e => {
      const bounds = mount.getBoundingClientRect();
      assembly.rotation.x = ((e.clientY - bounds.top) / bounds.height - .5) * .32;
      render();
    });
    mount.addEventListener('pointerleave', () => { assembly.rotation.x = 0; render(); });
  }
}
try { drawAssembly(); } catch { /* The static assembly remains visible without WebGL. */ }
