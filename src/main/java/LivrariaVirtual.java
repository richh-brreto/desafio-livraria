import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Eletronico;
import model.Impresso;
import model.Livro;
import model.Venda;

import java.util.List;
import java.util.Scanner;

public class LivrariaVirtual {
    private EntityManager em;

    public LivrariaVirtual(EntityManager em) {
        this.em = em;
    }

    Scanner scan = new Scanner(System.in);
    private final int MAX_IMPRESSOS = 10;
    private final int MAX_ELETRONICOS = 20;
    private final int MAX_VENDAS = 50;
    private int numImpressos;
    private int numEletronicos;
    private int numVendas;
    private Impresso impressos[] = new Impresso[MAX_IMPRESSOS];
    private Eletronico eletronicos[] = new Eletronico[MAX_ELETRONICOS];
    private Venda vendas[] = new Venda[MAX_VENDAS];

    // esse metodo não funcionava dinamicamente colocando livros no banco
    /*
    private void cadastrarLivro(){
        System.out.println("Qual tipo de livro será cadastrado?");
        String tipo = scan.nextLine().toLowerCase();

        if (tipo.equals("impresso") &&  numImpressos >= MAX_IMPRESSOS) {
            System.out.println("Sem espaço para cadastrar livros impressos!");
            return;
        }
        if (tipo.equals("eletronico") &&  numEletronicos >= MAX_ELETRONICOS) {
            System.out.println("Sem espaço para cadastrar livros eletrônicos!");
            return;
        }
        if (tipo.equals("ambos") &&  numEletronicos >= MAX_ELETRONICOS || numImpressos >= MAX_IMPRESSOS) {
            System.out.println("Sem espaço para cadastrar livros eletrônicos ou impressos!");
            return;
        }

        System.out.println("Qual o título do livro?");
        String titulo = scan.nextLine();
        System.out.println("Quem escreveu o livro?");
        String autores = scan.nextLine();
        System.out.println("Qual a editora do livro?");
        String editora = scan.nextLine();
        System.out.println("Qual o preço do livro?");
        float preco = scan.nextFloat();
        scan.nextLine();

        switch (tipo) {
            case "impresso": {
                System.out.println("Qual o valor do frete?");
                float frete = scan.nextFloat();
                System.out.println("Qual a quantidade em estoque?");
                int estoque = scan.nextInt();
                scan.nextLine();

                Impresso addImpresso = new Impresso(titulo, autores, editora, preco, frete, estoque);
                impressos[numImpressos] = addImpresso;

                numImpressos ++;
                System.out.println("model.Livro cadastrado!\n");
                break;
            }

            case "eletronico": {
                System.out.println("Qual o tamanho em mb do livro? (eletrônico)");
                int tamanho = scan.nextInt();
                scan.nextLine();

                Eletronico addEletronico = new Eletronico(titulo, autores, editora, preco, tamanho);
                eletronicos[numEletronicos] = addEletronico;

                numEletronicos ++;
                System.out.println("model.Livro cadastrado!\n");
                break;
            }

            case "ambos": {
                System.out.println("Qual o tamanho em mb do livro?");
                int tamanho = scan.nextInt();
                System.out.println("Qual o valor do frete?");
                float frete = scan.nextFloat();
                System.out.println("Qual a quantidade em estoque?");
                int estoque = scan.nextInt();
                scan.nextLine();

                Eletronico addEletronico = new Eletronico(titulo, autores, editora, preco, tamanho);
                Impresso addImpresso = new Impresso(titulo, autores, editora, preco, frete, estoque);

                impressos[numImpressos] = addImpresso;
                eletronicos[numEletronicos] = addEletronico;

                numImpressos ++;
                numEletronicos ++;

                System.out.println("model.Livro cadastrado!\n");
                break;
            }
        }
    }
    */

    public void cadastrarLivro() {
        System.out.println("Qual tipo de livro será cadastrado? (impresso / eletronico / ambos)");
        String tipo = scan.nextLine().toLowerCase();

        System.out.println("Qual o título do livro?");
        String titulo = scan.nextLine();
        System.out.println("Quem escreveu o livro?");
        String autores = scan.nextLine();
        System.out.println("Qual a editora do livro?");
        String editora = scan.nextLine();
        System.out.println("Qual o preço do livro?");
        float preco = scan.nextFloat();
        scan.nextLine();

        try {
            em.getTransaction().begin();

            switch (tipo) {
                case "impresso": {
                    System.out.println("Qual o valor do frete?");
                    float frete = scan.nextFloat();
                    System.out.println("Qual a quantidade em estoque?");
                    int estoque = scan.nextInt();
                    scan.nextLine();

                    Impresso addImpresso = new Impresso(titulo, autores, editora, preco, frete, estoque);
                    em.persist(addImpresso);
                    break;
                }

                case "eletronico": {
                    System.out.println("Qual o tamanho em mb do livro?");
                    int tamanho = scan.nextInt();
                    scan.nextLine();

                    Eletronico addEletronico = new Eletronico(titulo, autores, editora, preco, tamanho);
                    em.persist(addEletronico);
                    break;
                }

                case "ambos": {
                    System.out.println("Qual o tamanho em mb do livro?");
                    int tamanho = scan.nextInt();
                    System.out.println("Qual o valor do frete?");
                    float frete = scan.nextFloat();
                    System.out.println("Qual a quantidade em estoque?");
                    int estoque = scan.nextInt();
                    scan.nextLine();

                    Eletronico addEletronico = new Eletronico(titulo, autores, editora, preco, tamanho);
                    Impresso addImpresso = new Impresso(titulo, autores, editora, preco, frete, estoque);

                    em.persist(addEletronico);
                    em.persist(addImpresso);
                    break;
                }
                default:
                    System.out.println("Tipo inválido.");
                    em.getTransaction().rollback();
                    return;
            }

            em.getTransaction().commit();
            System.out.println("Livro(s) cadastrado(s) com sucesso no banco de dados!\n");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Erro ao salvar no banco: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // esse metodo não cadastrava no banco
    /*
    private void realizarVenda(){
        System.out.println("Qual o nome do cliente?");
        String cliente = scan.nextLine();
        System.out.println("Qual a quantidade de livros a comprar?");
        int quantidade = scan.nextInt();
        scan.nextLine();

        Venda venda = new Venda(cliente, quantidade);

        if (numVendas >= MAX_VENDAS){
            System.out.println("Não é possível fazer mais vendas!");
            return;
        }

        for (int i = 0; i < quantidade; i++) {
            System.out.println("Escolha o tipo do livro:");
            String tipo = scan.nextLine().toLowerCase();

            switch (tipo) {
                case "impresso":
                    listarLivrosImpressos();
                    System.out.println("Digite o índice do livro:");
                    int index = scan.nextInt();
                    scan.nextLine();

                    if (index >= 0 && index < numImpressos) {
                        Impresso escolhido = impressos[index];

                        if (escolhido.getEstoque() > 0) {
                            escolhido.atualizarEstoque();
                            venda.addLivro(escolhido, i);
                            System.out.println("model.Livro adicionado!\n");
                            break;
                        } else {
                            System.out.println("Estoque esgotado. Escolha outro.");
                            i--;
                        }
                    } else {
                        System.out.println("Índice inválido!\n");
                        i--;
                    }
                    break;

                case "eletronico":
                    listarLivrosEletronicos();
                    System.out.println("Digite o índice:");
                    int indexEletronico = scan.nextInt();
                    scan.nextLine();

                    if (indexEletronico >= 0 && indexEletronico < numEletronicos) {
                        venda.addLivro(eletronicos[indexEletronico], i);
                        System.out.println("model.Livro adicionado!\n");
                        break;
                    } else {
                        System.out.println("Índice inválido!\n");
                        i--;
                    }
                    break;
            }
        }

        vendas[numVendas] = venda;
        numVendas++;
        System.out.println("model.Venda finalizada com sucesso! Total: " + venda.getValor() + "\n");
    }
    */

    public void realizarVenda() {
        System.out.println("Qual o nome do cliente?");
        String nomeCliente = scan.nextLine();
        System.out.println("Quantos livros deseja comprar?");
        int qtd = scan.nextInt();
        scan.nextLine();

        Venda venda = new Venda();
        venda.setCliente(nomeCliente);

        try {
            em.getTransaction().begin();

            for (int i = 0; i < qtd; i++) {
                System.out.println("Venda do item " + (i + 1) + ": Digite o ID do livro desejado:");
                listarLivros();
                int idBusca = scan.nextInt();
                scan.nextLine();

                Livro livroEncontrado = em.find(Livro.class, idBusca);

                if (livroEncontrado != null) {
                    if (livroEncontrado instanceof Impresso) {
                        Impresso imp = (Impresso) livroEncontrado;
                        if (imp.getEstoque() > 0) {
                            imp.setEstoque(imp.getEstoque() - 1);
                            venda.getLivros().add(imp);
                            System.out.println("Livro impresso adicionado!");
                        } else {
                            System.out.println("Estoque esgotado! Escolha outro.");
                            i--;
                        }
                    } else {
                        venda.getLivros().add(livroEncontrado);
                        System.out.println("Livro eletrônico adicionado!");
                    }
                } else {
                    System.out.println("ID não encontrado no banco!");
                    i--;
                }
            }

            venda.calcularTotal();

            em.persist(venda);

            em.getTransaction().commit();
            System.out.println("Venda finalizada! Total: R$ " + venda.getValor());

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.err.println("Erro na venda: " + e.getMessage());
        }
    }

    // só é utilizado quando não é buscado no banco
    /*
    private void listarLivrosImpressos(){
        for (int i = 0; i < numImpressos; i++) {
            System.out.println("[" + i + "] " + impressos[i].toString());
        }
    }

    private void listarLivrosEletronicos(){
        for (int i = 0; i < numEletronicos; i++) {
            System.out.println("[" + i + "] " + eletronicos[i].toString());
        }
    }
     */

    private void listarLivros(){
        /*System.out.println("Livros Impressos: ");
        listarLivrosImpressos();

        System.out.println("\nLivros Eletrônicos: ");
        listarLivrosEletronicos();*/

            List<Livro> livros = em.createQuery("from Livro", Livro.class).getResultList();
            System.out.println("ID | Título | Autor | Preço | Tipo");
            for (Livro l : livros) {
                String tipo = (l instanceof Impresso) ? "Impresso" : "Eletrônico";
                System.out.println(l.getId() + " | " + l.getTitulo() + " | " + l.getAutores() + " | " + l.getPreco() + " | " + tipo);
        }
    }

    private void listarVendas(){
        /*if (numVendas == 0){
            System.out.println("Nenhuma venda registrada.");
            return;
        }

        for (int i = 0; i < numVendas; i++) {
            Venda v = vendas[i];
            System.out.println("-----------");
            System.out.println("model.Venda Número: " + v.getNumero());
            System.out.println("Cliente: " + v.getCliente());
            v.listarLivros();
            System.out.println("Valor total: " + v.getValor());
            System.out.println("----------- \n");


        } */

        List<Venda> lista = em.createQuery("SELECT v FROM Venda v", Venda.class).getResultList();

        for (Venda v : lista) {
            System.out.println("Cliente: " + v.getCliente() + " | Total: R$ " + v.getValor());
            System.out.println("Livros desta venda:");
            for (Livro l : v.getLivros()) {
                System.out.println(" - " + l.getTitulo());
            }
            System.out.println("--------------------------");
        }
    }

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LivrariaVirtual");
        EntityManager em = emf.createEntityManager();

        LivrariaVirtual livraria = new LivrariaVirtual(em);

        Scanner scan = new Scanner(System.in);
        int escolha = 0;

        while (escolha != 5){

            System.out.println("------ Escolha uma funcionalidade: ------");
            System.out.println("1. Cadastrar um livro.");
            System.out.println("2. Realizar Venda.");
            System.out.println("3. Listar livros.");
            System.out.println("4. Listar vendas.");
            System.out.println("5. Sair do programa.");
            escolha = scan.nextInt();
            scan.nextLine();

            switch (escolha) {
                case 1: livraria.cadastrarLivro(); break;
                case 2: livraria.realizarVenda(); break;
                case 3: livraria.listarLivros(); break;
                case 4: livraria.listarVendas(); break;
                case 5: System.out.println("Encerrando sistema"); break;
                default: System.out.println("Opção inválida!");
            }
        }

        em.close();
        emf.close();
    }
}
