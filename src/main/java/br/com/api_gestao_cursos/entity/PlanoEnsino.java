package br.com.api_gestao_cursos.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Representa um plano de ensino cadastrado no sistema
 */
@Entity
@Table(name = "plano_ensino")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanoEnsino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false, length = 500)
    private String objetivos;

    @OneToOne(mappedBy = "planoEnsino")
    private Curso curso;
}