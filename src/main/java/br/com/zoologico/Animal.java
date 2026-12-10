package br.com.zoologico;

/** Representa um animal cadastrado no zoológico. */
public class Animal {
    private int id;
    private String nome, especie, sexo, habitat, disponibilidade;
    private double peso;
    private int idade;

    public Animal() {}
    public Animal(int id, String nome, String especie, String sexo, double peso,
                  int idade, String habitat, String disponibilidade) {
        this.id=id; this.nome=nome; this.especie=especie; this.sexo=sexo;
        this.peso=peso; this.idade=idade; this.habitat=habitat;
        this.disponibilidade=disponibilidade;
    }
    public Animal(String nome, String especie, String sexo, double peso,
                  int idade, String habitat, String disponibilidade) {
        this(0,nome,especie,sexo,peso,idade,habitat,disponibilidade);
    }
    public int getId(){return id;} public void setId(int v){id=v;}
    public String getNome(){return nome;} public void setNome(String v){nome=v;}
    public String getEspecie(){return especie;} public void setEspecie(String v){especie=v;}
    public String getSexo(){return sexo;} public void setSexo(String v){sexo=v;}
    public double getPeso(){return peso;} public void setPeso(double v){peso=v;}
    public int getIdade(){return idade;} public void setIdade(int v){idade=v;}
    public String getHabitat(){return habitat;} public void setHabitat(String v){habitat=v;}
    public String getDisponibilidade(){return disponibilidade;} public void setDisponibilidade(String v){disponibilidade=v;}
}