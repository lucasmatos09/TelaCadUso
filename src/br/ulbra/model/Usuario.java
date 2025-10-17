/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.model;

/**
 *
 * @author aluno.saolucas
 */
public class Usuario {

    private int id_usuario;
    private String nome;
    private int idade;
    private double peso;
    private double altura;

    public Usuario(int id_usuario, String nome, int idade, double peso, double altura) {
        this.id_usuario = id_usuario;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;

    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String toString() {
        return "id_usuario: " + id_usuario + "nome: " + nome + "idade: " + idade + "peso: " + peso + "altura: " + altura;
    }
}
