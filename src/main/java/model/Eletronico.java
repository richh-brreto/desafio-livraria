package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Eletronico extends Livro {
    @Column
    private int tamanho;

    public Eletronico(String titulo, String autores, String editora, float preco, int tamanho) {
        super(titulo, autores, editora, preco);
        this.tamanho = tamanho;
    }

    public Eletronico(){
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tamanho: " + tamanho + "KB\n";
    }
}
