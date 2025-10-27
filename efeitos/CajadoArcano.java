package efeitos;

import java.util.List;

public class CajadoArcano implements Arma {
    @Override
    public void atacar(Personagem atacante, Personagem alvo) {
        if (atacante.getMana() < getCustoMana()) {
            System.out.println(atacante.getNome() + " não tem mana para Bola de Fogo!");
            return;
        }
        atacante.gastarMana(getCustoMana());
        int dano = 8;
        System.out.println(atacante.getNome() + " lança Bola de Fogo causando " + dano);
        alvo.receberDano(dano);
        System.out.println("→ Efeito especial: Queimadura aplicada.");
        alvo.adicionarEfeito(new Queimadura());
    }

    @Override
    public String getNome() { return "Cajado Arcano"; }

    @Override
    public int getCustoMana() { return 25; }

    @Override
    public boolean podeEquipar(Personagem p) {
        return p.getInteligencia() >= 12;
    }

    @Override
    public void atacarArea(efeitos.Personagem atacante, List<efeitos.Personagem> alvos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atacarArea'");
    }
}

