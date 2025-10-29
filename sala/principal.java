package sala;
public class principal {

    public static void main(String[] args) {
        System.out.println("Instanciando um objeto aluno...");

        Aluno joao = new Aluno();
        joao.setNome("Joao da Silva");
        joao.setProntuario("12345");

        Aluno jose = new Aluno("8080");

        Aluno maria = new Aluno("Maria Aparecida ", "1212") {
        };

        System.out.println("Aluno: " + joao.getProntuario() + "-" + joao.getNome());
        System.out.println("Prontuario do José: " + jose.getProntuario());
        System.out.println("Maria: " + maria.getNome() + maria.getProntuario());
    }
}
