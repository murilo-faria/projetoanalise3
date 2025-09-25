public class Autor {
    
private String nome;
private String cidade;
private Integer id;


public Autor(String nome, String cidade, Integer id) {
    this.nome = nome;
    this.cidade = cidade;
    this.id = id;
}


public Autor() {

}

public void exibirAutor() {
    System.out.println("Nome: " + nome);
    System.out.println("Cidade: " + cidade);
    System.out.println("ID: " + id);

}  

public void salvar() {
        System.out.println("Autor salvo: " + nome);
    }

    public void pesquisar() {
        System.out.println("Pesquisando autor: " + nome);
    }

    public void excluir() {
        System.out.println("Autor excluído: " + nome);
    }

    public void alterar(String novoNome, String novaCidade) {
        this.nome = novoNome;
        this.cidade = novaCidade;
        System.out.println("Autor alterado para: " + nome + ", " + cidade);
    }
    
}
