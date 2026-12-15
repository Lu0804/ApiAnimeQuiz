/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abenanteluciaanimequiz;

/**
 *
 * @author abenante.lucia
 */
public class Anime {
    
 private String nome;
 private double valoreConfronto;
 //private String genere

    public Anime(int id, String nome, double valoreConfronto) {
        this.nome = nome;
        this.valoreConfronto = valoreConfronto;
    }


    public String getNome() {
        return nome;
    }

    public double getValoreConfronto() {
        return valoreConfronto;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValoreConfronto(double valoreConfronto) {
        this.valoreConfronto = valoreConfronto;
    }
 
 
}
