package efeitos;

import java.util.List;
import java.util.Random;

public class MachadoDeGuerra implements Arma {
    private Random rand = new Random();

    @Override
    public void atacar(Personagem atacante, Personagem alvo) {
        int dano = 18;
        System.out.println(atacante.getNome() + " golpeia com Machado de Guerra causando " + dano);
        alvo.receberDano(dano);

        if (rand.nextInt(100) < 25) {
            System.out.println("→ Efeito especial: Golpe Esmagador! Atordoado aplicado.");
            alvo.adicionarEfeito(new Atordoado());
        }
    }

    @Override
    public String getNome() { return "Machado de Guerra"; }

    @Override
    public int getCustoMana() { return 5; }

    @Override
    public boolean podeEquipar(Personagem p) {
        return p.getForca() >= 15;
    }

    @Override
    public void atacarArea(Personagem atacante, List<Personagem> alvos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atacarArea'");
    }
}

