package br.edu.ifpb.repository;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import br.edu.ifpb.domain.Professor;

public final class InMemoryProfessorRepository {
    private final Sequence seq = new Sequence(1);
    private final Map<Integer, Professor> porId = new HashMap<>();
    private final Map<String, Integer> idPorNomeKey = new HashMap<>();

    public Professor criar(String nome) {
        String key = key(nome);
        if (idPorNomeKey.containsKey(key)) {
            throw new IllegalArgumentException("Professor já cadastrado com esse nome.");
        }

        int id = seq.nextInt();
        var p = new Professor(id, nome);

        porId.put(id, p);
        idPorNomeKey.put(key, id);
        return p;
    }

    public Optional<Professor> buscarPorId(int id) {
        return Optional.ofNullable(porId.get(id));
    }

    public List<Professor> listar() {
        return porId.values().stream()
                .sorted(Comparator.comparingInt(Professor::getId))
                .toList();
    }

    private static String key(String nome) {
        if (nome == null) return "";
        return nome.trim().toLowerCase(Locale.ROOT);
    }
}
