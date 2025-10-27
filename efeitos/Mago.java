package efeitos;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome);
        this.forca = 5;
        this.destreza = 7;
        this.inteligencia = 18;
        this.vida = 70;
        this.mana = 150;
    }

    // Regeneração de mana: +10 por turno
    @Override
    public void turnoFinalizado() {
        mana += 10;
        System.out.println(getNome() + " regenera 10 de mana. (Mana: " + mana + ")");
    }
}

