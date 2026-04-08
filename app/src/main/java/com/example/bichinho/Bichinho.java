package com.example.bichinho;

public class Bichinho {
    private int nivelFome;
    private int nivelFelicidade;


    public Bichinho() {
        this.nivelFome = 50;
        this.nivelFelicidade = 50;
    }

    public void comer() {
        this.nivelFome -= 20;
        if (this.nivelFome < 0) this.nivelFome = 0;
    }

    public void brincar() {
        this.nivelFelicidade += 20;
        this.nivelFome += 10; // Brincar dá fome!
        if (this.nivelFelicidade > 100) this.nivelFelicidade = 100;
    }

    public String obterHumor() {
        if (this.nivelFome > 70) {
            return "Com Fome";
        } else if (this.nivelFelicidade > 60) {
            return "Feliz";
        } else {
            return "Neutro";
        }
    }
}