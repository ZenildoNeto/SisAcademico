package br.edu.ifpb.service;

import br.edu.ifpb.domain.MatriculaDisciplina;
import br.edu.ifpb.domain.MatriculaEstagio;
import br.edu.ifpb.domain.TipoComponente;
import br.edu.ifpb.repository.InMemoryAlunoRepository;
import br.edu.ifpb.repository.InMemoryComponenteRepository;

public final class LancamentoService {
    private final InMemoryAlunoRepository alunoRepo;
    private final InMemoryComponenteRepository componenteRepo;

    public LancamentoService(InMemoryAlunoRepository alunoRepo, InMemoryComponenteRepository componenteRepo) {
        this.alunoRepo = alunoRepo;
        this.componenteRepo = componenteRepo;
    }

    public MatriculaDisciplina registrarNotaDisciplina(
            int matriculaAluno, int disciplinaId, int indiceNota1Base, double valor
    ) { // UC07
        var aluno = alunoRepo.buscarPorMatricula(matriculaAluno)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));
        var comp = componenteRepo.buscarPorId(disciplinaId)
                .orElseThrow(() -> new IllegalArgumentException("Componente não encontrado."));

        if (comp.getTipo() != TipoComponente.DISCIPLINA) {
            throw new IllegalArgumentException("ID informado não é de disciplina.");
        }

        var mat = aluno.getMatriculaDoComponente(disciplinaId)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não matriculado nessa disciplina."));

        if (!(mat instanceof MatriculaDisciplina md)) {
            throw new IllegalStateException("Matrícula incompatível com disciplina.");
        }

        md.setNota(indiceNota1Base, valor);
        return md;
    }

    public MatriculaEstagio registrarMediaEstagio(int matriculaAluno, int estagioId, double media) { // UC08
        var aluno = alunoRepo.buscarPorMatricula(matriculaAluno)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));
        var comp = componenteRepo.buscarPorId(estagioId)
                .orElseThrow(() -> new IllegalArgumentException("Componente não encontrado."));

        if (comp.getTipo() != TipoComponente.ESTAGIO) {
            throw new IllegalArgumentException("ID informado não é de estágio.");
        }

        var mat = aluno.getMatriculaDoComponente(estagioId)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não matriculado nesse estágio."));

        if (!(mat instanceof MatriculaEstagio me)) {
            throw new IllegalStateException("Matrícula incompatível com estágio.");
        }

        me.setMedia(media);
        return me;
    }
}
