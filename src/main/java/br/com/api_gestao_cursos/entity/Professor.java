package br.com.api_gestao_cursos.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Representa um professor cadastrado no sistema
 */
@Entity
@Table(name = "professor")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String especialidade;

    @OneToMany(mappedBy = "professor")
    private Set<Curso> cursos = new HashSet<>();

}