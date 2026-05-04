package br.com.fiap.EnzoGrisolia555706.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "bebidas")
public class Bebida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private Double preco;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = true)
    private Integer volumeMl;

    @Column(nullable = false)
    private Boolean alcoolica;

    public Bebida() {}

    public Bebida(String nome, Double preco, String tipo, Integer volumeMl, Boolean alcoolica) {
        this.nome = nome;
        this.preco = preco;
        this.tipo = tipo;
        this.volumeMl = volumeMl;
        this.alcoolica = alcoolica;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Integer getVolumeMl() { return volumeMl; }
    public void setVolumeMl(Integer volumeMl) { this.volumeMl = volumeMl; }

    public Boolean getAlcoolica() { return alcoolica; }
    public void setAlcoolica(Boolean alcoolica) { this.alcoolica = alcoolica; }
}
