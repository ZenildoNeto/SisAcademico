package br.edu.ifpb.domain;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class Aluno {
    private final int matricula;
    private final String nome;

    private final Map<Integer, MatriculaComponente> matriculasPorComponenteId = new HashMap<>();

    public Aluno(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = Objects.requireNonNull(nome).trim();
        if (this.nome.isEmpty()) throw new IllegalArgumentException("Nome do aluno é obrigatório.");
    }

    public int getMatricula() { return matricula; }
    public String getNome() { return nome; }

    public Collection<MatriculaComponente> getMatriculas() {
        return Collections.unmodifiableCollection(matriculasPorComponenteId.values());
    }

    public Optional<MatriculaComponente> getMatriculaDoComponente(int componenteId) {
        return Optional.ofNullable(matriculasPorComponenteId.get(componenteId));
    }

    public void vincular(MatriculaComponente m) {
        Objects.requireNonNull(m);
        matriculasPorComponenteId.put(m.getComponenteId(), m);
    }

    @Override
    public String toString() {
        return "Aluno{matricula=%d, nome='%s'}".formatted(matricula, nome);
    }
}
