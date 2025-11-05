import java.util.ArrayList;

public class Turma {
    private ArrayList<Disciplina> Disciplinas;
    private ArrayList<Aluno> Alunos;
    private String nome;
    public ArrayList<Disciplina> getDisciplinas() {
        return Disciplinas;
    }
    public void setDisciplinas(ArrayList<Disciplina> disciplinas) {
        Disciplinas = disciplinas;
    }
    public ArrayList<Aluno> getAlunos() {
        return Alunos;
    }
    public void setAlunos(ArrayList<Aluno> alunos) {
        Alunos = alunos;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getSemestre() {
        return semestre;
    }
    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
    private int semestre;
}
