public class livros {
    public void salvar() {
        System.out.println("Livro salvo: " + nome);
    }

    public void pesquisar() {
        System.out.println("Pesquisando livro: " + nome);
    }

    public void excluir() {
        System.out.println("Livro excluído: " + nome);
    }

    public void alterar(String novoNome, String novaResenha, Integer novoId, Integer novaEdicao, Integer novoAno, Integer novoNPaginas) {
        this.nome = novoNome;
        this.resenha = novaResenha;
        this.id = novoId;
        this.edição = novaEdicao;
        this.ano_publicacao = novoAno;
        this.n_paginas = novoNPaginas;
        System.out.println("Livro alterado para: " + nome);
    }

private String nome;
private String resenha;
private Integer id;
private Integer edição;
private Integer ano_publicacao;
private Integer n_paginas;


public livros(String nome, String resenha, Integer id, Integer edição, Integer ano_publicacao, Integer n_paginas) {
    this.nome = nome;
    this.resenha = resenha;
    this.id = id;
    this.edição = edição;
    this.ano_publicacao = ano_publicacao;
    this.n_paginas = n_paginas;
}

public livros() {   

}

public void exibirlivro() {
    System.out.println("Nome: " + nome);
    System.out.println("Resenha: " + resenha);
    System.out.println("ID: " + id);
    System.out.println("Edição: " + edição);
    System.out.println("Ano de Publicação: " + ano_publicacao);
    System.out.println("Número de Páginas: " + n_paginas);

}
}