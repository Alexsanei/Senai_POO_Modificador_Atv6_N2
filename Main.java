public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();

        aluno1.nome = "Rafaela";
        aluno1.matricula = "1025478";
        aluno1.setIdade(25);
        aluno1.exibirDados();
        System.out.println("Idade: " + aluno1.getIdade());
        aluno1.valorIdade();
        System.out.println();

        aluno2.nome = "Jurema";
        aluno2.matricula = "6853477";
        aluno2.setIdade(32);
        aluno2.exibirDados();
        System.out.println("Idade: " + aluno2.getIdade());
        aluno2.valorIdade();
    }
}
