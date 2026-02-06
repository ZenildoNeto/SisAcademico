package br.edu.ifpb.repository;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import br.edu.ifpb.domain.Aluno;

public final class InMemoryAlunoRepository {
    private final Sequence seq = new Sequence(1);
    private final Map<Integer, Aluno> porMatricula = new HashMap<>();
    private final Map<String, Integer> matriculaPorNomeKey = new HashMap<>();

    public Aluno criar(String nome) {
        String key = key(nome);
        if (matriculaPorNomeKey.containsKey(key)) {
            throw new IllegalArgumentException("Aluno já cadastrado com esse nome.");
        }

        int mat = seq.nextInt();
        var a = new Aluno(mat, nome);

        porMatricula.put(mat, a);
        matriculaPorNomeKey.put(key, mat);
        return a;
    }

    public Optional<Aluno> buscarPorMatricula(int matricula) {
        return Optional.ofNullable(porMatricula.get(matricula));
    }

    public List<Aluno> listar() {
        return porMatricula.values().stream()
                .sorted(Comparator.comparingInt(Aluno::getMatricula))
                .toList();
    }

    private static String key(String nome) {
        if (nome == null) return "";
        return nome.trim().toLowerCase(Locale.ROOT);
    }
}
