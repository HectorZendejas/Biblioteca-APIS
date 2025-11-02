package Controller;

import Entidades_Model.EntidadeDisciplina;
import Vision.ViewDisciplina;

import java.util.List;

public class ControllerDisciplina {
    private ViewDisciplina view;
    private List<EntidadeDisciplina> listaDisciplinas;

    // Construtor para inicializar o controlador com uma lista de disciplinas
    public ControllerDisciplina(List<EntidadeDisciplina> listaDisciplinas) {
        this.listaDisciplinas = listaDisciplinas; // Inicializa a lista de disciplinas
        this.view = new ViewDisciplina(this); // Inicializa a visão com este controlador
    }

    // Método para obter a lista de disciplinas
    public List<EntidadeDisciplina> getListaDisciplinas() {
        return listaDisciplinas;
    }

    // Método para definir a lista de disciplinas
    public void setListaDisciplinas(List<EntidadeDisciplina> listaDisciplinas) {
        this.listaDisciplinas = listaDisciplinas;
    }
}
