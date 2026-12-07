package br.com.api_gestao_cursos.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Representa um aluno cadastrado no sistema
 */
@Entity
@Table(name = "aluno")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @ManyToMany(mappedBy = "alunos")
    private Set<Curso> cursos = new HashSet<>();
}