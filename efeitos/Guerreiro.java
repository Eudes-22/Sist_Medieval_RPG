package efeitos;

public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome);
        this.forca = 15;
        this.destreza = 8;
        this.inteligencia = 5;
        this.vida = 120;
        this.mana = 50;
    }

    // Pele Dura: reduz 20% do dano recebido
    @Override
    protected int modificarDanoRecebido(int dano) {
        int reduzido = Math.round(dano * 80 / 100.0f);
        return reduzido;
    }
}

