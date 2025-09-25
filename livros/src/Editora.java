public class Editora {
    
private Integer id;
private String nome_editora;



public Editora(Integer id, String nome_editora) {
    this.id = id;
    this.nome_editora = nome_editora;
}

public Editora() {

}


public void exibirEditora() {
    System.out.println("ID: " + id);
    System.out.println("Nome da Editora: " + nome_editora);

}   



public void salvar() {
        System.out.println("Editora salva: " + nome_editora);
    }

    public void pesquisar() {
        System.out.println("Pesquisando editora: " + nome_editora);
    }

    public void excluir() {
        System.out.println("Editora excluída: " + nome_editora);
    }

    public void alterar(String novoNome) {
        this.nome_editora = novoNome;
        System.out.println("Editora alterada para: " + nome_editora);
    }
   



}

