package br.edu.ifpb.service;

import br.edu.ifpb.domain.MatriculaDisciplina;
import br.edu.ifpb.domain.MatriculaEstagio;
import br.edu.ifpb.domain.TipoComponente;
import br.edu.ifpb.repository.InMemoryAlunoRepository;
import br.edu.ifpb.repository.InMemoryComponenteRepository;

public final class MatriculaService {
    private final InMemoryAlunoRepository alunoRepo;
    private final InMemoryComponenteRepository componenteRepo;

    public MatriculaService(InMemoryAlunoRepository alunoRepo, InMemoryComponenteRepository componenteRepo) {
        this.alunoRepo = alunoRepo;
        this.componenteRepo = componenteRepo;
    }

    public void matricularAlunoEmDisciplina(int matriculaAluno, int disciplinaId) { // UC05
        var aluno = alunoRepo.buscarPorMatricula(matriculaAluno)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));
        var comp = componenteRepo.buscarPorId(disciplinaId)
                .orElseThrow(() -> new IllegalArgumentException("Componente não encontrado."));

        if (comp.getTipo() != TipoComponente.DISCIPLINA) {
            throw new IllegalArgumentException("ID informado não é de disciplina.");
        }

        aluno.vincular(new MatriculaDisciplina(disciplinaId));
    }

    public void matricularAlunoEmEstagio(int matriculaAluno, int estagioId) { // UC06
        var aluno = alunoRepo.buscarPorMatricula(matriculaAluno)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));
        var comp = componenteRepo.buscarPorId(estagioId)
                .orElseThrow(() -> new IllegalArgumentException("Componente não encontrado."));

        if (comp.getTipo() != TipoComponente.ESTAGIO) {
            throw new IllegalArgumentException("ID informado não é de estágio.");
        }

        aluno.vincular(new MatriculaEstagio(estagioId));
    }
}
