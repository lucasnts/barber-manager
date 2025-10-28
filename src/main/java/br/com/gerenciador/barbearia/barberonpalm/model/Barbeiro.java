package br.com.gerenciador.barbearia.barberonpalm.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Barbeiro {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    @OneToMany(mappedBy = "barbeiro", cascade = CascadeType.ALL)
    private List<Cliente> fila;

    private String senha; //
    private long minutos;


    // Getters e setters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Cliente> getFila() {
        return fila;
    }

    public void setFila(List<Cliente> fila) {
        this.fila = fila;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public long getMinutos() {
        return minutos;
    }

    public void setMinutos(long minutos) {
        this.minutos = minutos;
    }
}
