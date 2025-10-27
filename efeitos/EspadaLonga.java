package efeitos;

import java.util.List;
import java.util.Random;

public class EspadaLonga implements Arma {
    private Random rand = new Random();

    @Override
    public void atacar(Personagem atacante, Personagem alvo) {
        int dano = 15;
        System.out.println(atacante.getNome() + " ataca com Espada Longa causando " + dano);
        alvo.receberDano(dano);

        // 30% chance de causar sangramento
        if (rand.nextInt(100) < 30) {
            System.out.println("→ Efeito especial: Corte Profundo! Sangramento aplicado.");
            alvo.adicionarEfeito(new Sangramento());
        }
    }

    @Override
    public String getNome() { return "Espada Longa"; }

    @Override
    public int getCustoMana() { return 0; }

    @Override
    public boolean podeEquipar(Personagem p) {
        return p.getForca() >= 10;
    }

    @Override
    public void atacarArea(Personagem atacante, List<Personagem> alvos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atacarArea'");
    }
}

