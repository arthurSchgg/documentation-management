package br.com.gestao_documentacao.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "produto",
        indexes = {
                @Index(name = "idx_numero_serie", columnList = "numero_serie")
        }
)
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50, name = "numero_serie", unique = true)
    private String numeroSerie;

    @Column(nullable = false, length = 100)
    private String modelo;

    @Column(nullable = false, length = 100, name = "linha_producao")
    private String linhaProducao;

    @Column(nullable = false)
    private LocalDate dataFabricacao;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL)
    private Set<DocumentoTecnico> documentoTecnicos;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL)
    private Set<Certificado> certificados;

}