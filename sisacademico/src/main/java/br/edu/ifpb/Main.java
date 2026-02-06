package br.edu.ifpb;

import br.edu.ifpb.repository.InMemoryAlunoRepository;
import br.edu.ifpb.repository.InMemoryComponenteRepository;
import br.edu.ifpb.repository.InMemoryProfessorRepository;
import br.edu.ifpb.service.CadastroService;
import br.edu.ifpb.service.ConsultaService;
import br.edu.ifpb.service.LancamentoService;
import br.edu.ifpb.service.MatriculaService;
import br.edu.ifpb.ui.ConsoleUI;

public final class Main {
    public static void main(String[] args) {
        var alunoRepo = new InMemoryAlunoRepository();
        var professorRepo = new InMemoryProfessorRepository();
        var componenteRepo = new InMemoryComponenteRepository();

        var cadastro = new CadastroService(alunoRepo, professorRepo, componenteRepo);
        var matricula = new MatriculaService(alunoRepo, componenteRepo);
        var lancamento = new LancamentoService(alunoRepo, componenteRepo);
        var consulta = new ConsultaService(alunoRepo, componenteRepo);

        new ConsoleUI(cadastro, matricula, lancamento, consulta).run();
    }
}
