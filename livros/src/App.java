public class App {
    public static void main(String[] args) throws Exception {
   

    livros livro1 = new livros("O Senhor dos Anéis", "Uma épica aventura na Terra Média", 1, 3, 1954, 1216);
    Autor autor1 = new Autor("J.R.R. Tolkien", "Bloemfontein, África do Sul", 1);
    Editora editora1 = new Editora(1, "HarperCollins");                     
    TipoCapa capa1 = new TipoCapa(1, "Capa Dura");

    livros livro2 = new livros("1984", "Uma distopia sombria sobre vigilância e controle", 2, 1, 1949, 328);
    Autor autor2 = new Autor("George Orwell", "Motihari, Índia", 2);
    Editora editora2 = new Editora(2, "Secker & Warburg");
    TipoCapa capa2 = new TipoCapa(2, "Capa Mole");  

    livros livro3 = new livros("O Grande Gatsby", "Uma crítica à sociedade americana dos anos 1920", 3, 2, 1925, 180);
    Autor autor3 = new Autor("F. Scott Fitzgerald", "Saint Paul, Minnesota, EUA", 3);
    Editora editora3 = new Editora(3, "Charles Scribner's Sons");
    TipoCapa capa3 = new TipoCapa(3, "Capa Dura");

    livros livro4 = new livros("Matar a Saudade", "Um romance emocionante sobre amor e perda", 4, 1, 2020, 350);
    Autor autor4 = new Autor("João Silva", "Lisboa, Portugal", 4);
    Editora editora4 = new Editora(4, "Porto Editora"); 
    TipoCapa capa4 = new TipoCapa(4, "Capa Mole");

    


    System.out.println("--- Livro 1 ---");
    livro1.exibirlivro();
    System.out.println("\n--- Livro 2 ---");
    livro2.exibirlivro();
    System.out.println("\n--- Livro 3 ---");
    livro3.exibirlivro();
    System.out.println("\n--- Livro 4 ---");
    livro4.exibirlivro();    
    
    
    System.out.println("----------------------");
    editora1.exibirEditora();
    System.out.println("----------------------");
    editora2.exibirEditora();   
    
    System.out.println("----------------------");
    autor1.exibirAutor();
    System.out.println("----------------------");
    autor2.exibirAutor();   
   
    System.out.println("----------------------");
    capa1.exibirTipoCapa();
    System.out.println("----------------------");
    capa2.exibirTipoCapa();
    
    System.out.println("----------------------");
    capa1.pesquisar();
    System.out.println("----------------------");
    capa2.pesquisar();

    System.out.println("----------------------");
    livro1.salvar();
    System.out.println("----------------------");
    livro2.pesquisar(); 
    System.out.println("----------------------");
    livro3.excluir();
    System.out.println("----------------------");
    livro4.alterar("Matar a Saudade - Edição Especial", "Um romance emocionante sobre amor, perda e redenção", 4, 2, 2021, 400);

    }

}
