package br.edu.ifpb.service;

import java.util.List;

import br.edu.ifpb.domain.Aluno;
import br.edu.ifpb.domain.ComponenteAcademico;
import br.edu.ifpb.domain.Disciplina;
import br.edu.ifpb.domain.Estagio;
import br.edu.ifpb.domain.Professor;
import br.edu.ifpb.repository.InMemoryAlunoRepository;
import br.edu.ifpb.repository.InMemoryComponenteRepository;
import br.edu.ifpb.repository.InMemoryProfessorRepository;

public final class CadastroService {
    private final InMemoryAlunoRepository alunoRepo;
    private final InMemoryProfessorRepository professorRepo;
    private final InMemoryComponenteRepository componenteRepo;

    public CadastroService(InMemoryAlunoRepository alunoRepo,
                           InMemoryProfessorRepository professorRepo,
                           InMemoryComponenteRepository componenteRepo) {
        this.alunoRepo = alunoRepo;
        this.professorRepo = professorRepo;
        this.componenteRepo = componenteRepo;
    }

    public Aluno cadastrarAluno(String nome) { return alunoRepo.criar(nome); }                  // UC01
    public Professor cadastrarProfessor(String nome) { return professorRepo.criar(nome); }      // UC02

    public Disciplina cadastrarDisciplina(String nome, int professorId) {                       // UC03
        var prof = professorRepo.buscarPorId(professorId)
                .orElseThrow(() -> new IllegalArgumentException("Professor não encontrado."));
        return componenteRepo.criarDisciplina(nome, prof);
    }

    public Estagio cadastrarEstagio(String nome, int orientadorId) {                            // UC04
        var prof = professorRepo.buscarPorId(orientadorId)
                .orElseThrow(() -> new IllegalArgumentException("Professor não encontrado."));
        return componenteRepo.criarEstagio(nome, prof);
    }

    public List<Aluno> listarAlunos() { return alunoRepo.listar(); }
    public List<Professor> listarProfessores() { return professorRepo.listar(); }
    public List<ComponenteAcademico> listarComponentes() { return componenteRepo.listar(); }
}
