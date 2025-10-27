package efeitos;

import java.util.Random;

public class Arqueiro extends Personagem {
    private Random rand = new Random();

    public Arqueiro(String nome) {
        super(nome);
        this.forca = 8;
        this.destreza = 15;
        this.inteligencia = 7;
        this.vida = 90;
        this.mana = 80;
    }

    // Esquiva: 25% de chance de evitar o ataque (retorna 0 dano)
    @Override
    protected int modificarDanoRecebido(int dano) {
        if (rand.nextInt(100) < 25) {
            System.out.println(getNome() + " esquivou do ataque!");
            return 0;
        }
        return dano;
    }
}

