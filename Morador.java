public class Morador {
  // Atributos do objeto
   private String endereco;
   private String nome;
   private int idade;
   private int rg;

   // Getters and Setters
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getRg() {
        return rg;
    }

    public void setRg(int rg) {
        this.rg = rg;
    }

    public void cadastrarEndereco(String endereco) {
        setEndereco(endereco);
    }
}
