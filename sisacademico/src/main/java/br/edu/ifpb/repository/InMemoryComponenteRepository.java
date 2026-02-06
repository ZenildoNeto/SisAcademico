package br.edu.ifpb.repository;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import br.edu.ifpb.domain.ComponenteAcademico;
import br.edu.ifpb.domain.Disciplina;
import br.edu.ifpb.domain.Estagio;
import br.edu.ifpb.domain.Professor;

public final class InMemoryComponenteRepository {
    private final Sequence seq = new Sequence(1);
    private final Map<Integer, ComponenteAcademico> porId = new HashMap<>();
    private final Map<String, Integer> idPorNomeKey = new HashMap<>();

    public Disciplina criarDisciplina(String nome, Professor professor) {
        String key = key(nome);
        if (idPorNomeKey.containsKey(key)) {
            throw new IllegalArgumentException("Componente já cadastrado com esse nome.");
        }

        int id = seq.nextInt();
        var d = new Disciplina(id, nome, professor);

        porId.put(id, d);
        idPorNomeKey.put(key, id);
        return d;
    }

    public Estagio criarEstagio(String nome, Professor orientador) {
        String key = key(nome);
        if (idPorNomeKey.containsKey(key)) {
            throw new IllegalArgumentException("Componente já cadastrado com esse nome.");
        }

        int id = seq.nextInt();
        var e = new Estagio(id, nome, orientador);

        porId.put(id, e);
        idPorNomeKey.put(key, id);
        return e;
    }

    public Optional<ComponenteAcademico> buscarPorId(int id) {
        return Optional.ofNullable(porId.get(id));
    }

    public List<ComponenteAcademico> listar() {
        return porId.values().stream()
                .sorted(Comparator.comparingInt(ComponenteAcademico::getId))
                .toList();
    }

    private static String key(String nome) {
        if (nome == null) return "";
        return nome.trim().toLowerCase(Locale.ROOT);
    }
}
