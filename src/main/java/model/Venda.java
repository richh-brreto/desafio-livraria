package model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "venda")
public class Venda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToMany
    @JoinTable(
            name = "venda_livros",
            joinColumns = @JoinColumn(name = "venda_id"),
            inverseJoinColumns = @JoinColumn(name = "livro_id")
    )
    private List<Livro> livros = new ArrayList<>();
    private int numero;
    private static int numVendas;
    private String cliente;
    private float valor;

    public Venda(List<Livro> livros, int numero, String cliente, float valor) {
        this.livros = livros;
        this.numero = numero;
        this.cliente = cliente;
        this.valor = valor;
    }

    public void addLivro(Livro l, int index){
        livros.add(index, l);

        if (l instanceof Impresso) {
            Impresso impresso = (Impresso) l;
            this.valor += impresso.getPreco() + impresso.getFrete();
        } else {
            this.valor += l.getPreco();
        }
        System.out.println("Livro " + l.getTitulo() + " Adicionado na posição " + index + "\n");
    }

    public void listarLivros(){
        System.out.println("Produtos desta venda:");
        for (int i = 0; i < livros.size(); i++) {
            if (!(livros.isEmpty())) {
                System.out.println("- " + livros.toString());
            }
        }
    }

    public void calcularTotal() {
        float soma = 0;
        for (Livro l : livros) {
            soma += l.getPreco();

            if (l instanceof Impresso) {
                soma += ((Impresso) l).getFrete();
            }
        }
        this.valor = soma;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public Venda(){
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getNumVendas() {
        return numVendas;
    }

    public void setNumVendas(int numVendas) {
        this.numVendas = numVendas;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
