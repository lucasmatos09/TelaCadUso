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
public class Treino {

    private int id_treino;
    private String tipo;
    private double duracao;
    private double calorias;
    private String data_treino;
    private int id_usuario;

    public Treino(int id_treino, String tipo, double duracao, double calorias, String data_treino, int id_usuario) {
        this.id_treino = id_treino;
        this.tipo = tipo;
        this.duracao = duracao;
        this.calorias = calorias;
        this.data_treino = data_treino;
        this.id_usuario = id_usuario;

    }

    public int getId_treino() {
        return id_treino;
    }

    public void setId_treino(int id_treino) {
        this.id_treino = id_treino;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public double getCalorias() {
        return calorias;
    }

    public void setCalorias(double calorias) {
        this.calorias = calorias;
    }

    public String getData_treino() {
        return data_treino;
    }

    public void setData_treino(String data_treino) {
        this.data_treino = data_treino;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String toString() {
        return "id_treino: " + id_treino + "tipo: " + tipo + "duracao: " + duracao + "calorias: " + calorias + "data_treino: " + data_treino + "id_usuario: " + id_usuario;
    }
}
