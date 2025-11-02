package Model;

public abstract class Aluno {
    // Métodos abstratos
    public abstract Aluno buscarPorId(Integer id);
    public abstract Aluno buscarPorCurso(String cursoProcurado);
    public abstract Boolean ativoPresencial();

    // Construtor
    public Aluno(int ID, String nome, String curso, String modalidade, String status) {
        this.ID = ID;
        this.nome = nome;
        this.curso = curso;
        this.modalidade = modalidade;
        this.status = status;
    }

    // Atributos
    private String status;
    private int ID;
    private String curso;
    private int indiceAtual = 0;
    private String modalidade;
    private String nome;
    private Disciplina[] arrayDisciplina = new Disciplina[10];


    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getModalidade() {
        return modalidade;
    }

    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Disciplina[] getArrayDisciplina() {
        return arrayDisciplina;
    }

    public void setArrayDisciplina(Disciplina[] arrayDisciplina) {
        this.arrayDisciplina = arrayDisciplina;
    }

    public int getIndiceAtual() {
        return indiceAtual;
    }

    public void setIndiceAtual(int indiceAtual) {
        this.indiceAtual = indiceAtual;
    }

    // Sobrescrita do método toString
    @Override
    public String toString() {
        return "Estudante{" +
                "ID=" + getID() +
                ", Nome='" + getNome() + '\'' +
                ", Curso='" + getCurso() + '\'' +
                ", Modalidade='" + getModalidade() + '\'' +
                ", Status='" + getStatus() + '\'' +
                '}';
    }
}
