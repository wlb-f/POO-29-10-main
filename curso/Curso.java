import java.util.ArrayList;

public class Curso {
   private ArrayList <Turma> turmas; 
   private ArrayList<Disciplina> disciplinas;
   private String nome;
   private int duracao;
   public ArrayList<Turma> getTurmas() {
      return turmas;
   }
   public void setTurmas(ArrayList<Turma> turmas) {
      this.turmas = turmas;
   }
   public ArrayList<Disciplina> getDisciplinas() {
      return disciplinas;
   }
   public void setDisciplinas(ArrayList<Disciplina> disciplinas) {
      this.disciplinas = disciplinas;
   }
   public String getNome() {
      return nome;
   }
   public void setNome(String nome) {
      this.nome = nome;
   }
   public int getDuracao() {
      return duracao;
   }
   public void setDuracao(int duracao) {
      this.duracao = duracao;
   }

    
}