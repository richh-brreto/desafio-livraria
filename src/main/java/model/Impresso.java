package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Impresso extends Livro {
    @Column
    private float frete;
    @Column
    private int estoque;

    public void atualizarEstoque(){
        setEstoque(estoque - 1);
        System.out.println("Estoque atualizado: Subtraído uma unidade.");
    }

    public Impresso(String titulo, String autores, String editora, float preco, float frete, int estoque) {
        super(titulo, autores, editora, preco);
        this.frete = frete;
        this.estoque = estoque;
    }

    public Impresso(){
    }

    public float getFrete() {
        return frete;
    }

    public void setFrete(float frete) {
        this.frete = frete;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    @Override
    public String toString() {
        return super.toString() + " | Frete: R$" + frete + " | Estoque: " + estoque + "\n";
    }
}
