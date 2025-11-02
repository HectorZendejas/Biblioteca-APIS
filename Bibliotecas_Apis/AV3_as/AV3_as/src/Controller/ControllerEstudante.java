package Controller;

import Entidades_Model.EntidadeEstudante;
import Model.Aluno;
import Vision.ViewEstudante;

import java.util.List;

public class ControllerEstudante {
    private ViewEstudante visao;
    private List<EntidadeEstudante> listaDeEstudantes;
    // Construtor para inicializar o controlador com a lista de estudantes
    public ControllerEstudante(List<EntidadeEstudante> listaDeEstudantes) {
        this.listaDeEstudantes = listaDeEstudantes;
        inicializarVisao();
    }
    // Inicializa a instância de visualização
    private void inicializarVisao() {
        this.visao = new ViewEstudante(this);
    }
    // Método privado para exibir os detalhes de um estudante
    private void exibirDetalhes(Aluno aluno) {
        visao.exibeDetalhesEstudante(aluno);
    }
    // Procura estudantes pelo curso e exibe detalhes
    public void procuraCurso(String curso) {
        listaDeEstudantes.forEach(estudante -> {
            Aluno estudanteEncontrado = estudante.buscarPorCurso(curso);
            if (estudanteEncontrado != null) {
                exibirDetalhes(estudanteEncontrado);
            }
        });
    }

    // Retorna a lista de estudantes gerenciados
    public List<EntidadeEstudante> getListaDeEstudantes() {
        return this.listaDeEstudantes;
    }
    public void setListaDeEstudantes(List<EntidadeEstudante> listaDeEstudantes) {
        if (listaDeEstudantes != null) {
            this.listaDeEstudantes = listaDeEstudantes;
        }
    }
    public void procuraID(Integer id) {
        listaDeEstudantes.forEach(estudante -> {
            Aluno estudanteEncontrado = estudante.buscarPorId(id);
            if (estudanteEncontrado != null) {
                exibirDetalhes(estudanteEncontrado);
            }
        });
    }
}
