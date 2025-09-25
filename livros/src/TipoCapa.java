public class TipoCapa {
 
    private Integer id;
    private String descricao;

    public TipoCapa(Integer id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public TipoCapa() {
    }

    public void exibirTipoCapa() {
        System.out.println("ID: " + id);
        System.out.println("Descrição: " + descricao);
    }

       public void salvar() {
        System.out.println("Tipo de capa salvo: " + descricao);
    }

    public void pesquisar() {
        System.out.println("Pesquisando tipo de capa: " + descricao);
    }

    public void excluir() {
        System.out.println("Tipo de capa excluído: " + descricao);
    }

    public void alterar(String novaDescricao) {
        this.descricao = novaDescricao;
        System.out.println("Tipo de capa alterado para: " + descricao);
    }

}
