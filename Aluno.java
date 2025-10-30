public class Aluno {
    public String nome;
    private int idade; // a idade do aluno, acessível apenas dentro da classe.
    protected String matricula; //o número de matrícula do aluno, acessível por subclasses e classes do mesmo pacote

        public void exibirDados(){
            System.out.println("Nome do aluno: " + nome + "\nMatrícula: " + matricula);
        }
//um método privado que verifica se a idade é válida (maior que 0) e imprime uma mensagem
        public void valorIdade(){ 
            if (idade < 0) {
                System.out.println("Erro! ");
            }
            else{
                System.out.println("Idade válida! " + idade);
            }
        }
        public int getIdade() {
            return idade;
        }
        public void setIdade(int idade) {
            this.idade = idade;
        }
}
