package efeitos;

import java.util.List;

public class ArcoElfico implements Arma {
    public void atacar(Personagem atacante, Personagem alvo) {
        int dano = 12;
        if (atacante.getMana() < getCustoMana()) {
            System.out.println(atacante.getNome() + " não tem mana para usar Chuva de Flechas. Ataque normal:");
            alvo.receberDano(dano);
            return;
        }
        // gasta mana e ataca o único alvo (caso seja usado como ataque normal)
        atacante.gastarMana(getCustoMana());
        System.out.println(atacante.getNome() + " dispara flechas (Arco Élfico) em " + alvo.getNome() + " causando " + dano);
        alvo.receberDano(dano);
    }

    // ataque em área — chama para todos
    public void atacarArea(Personagem atacante, List<Personagem> alvos) {
        if (atacante.getMana() < getCustoMana()) {
            System.out.println(atacante.getNome() + " não tem mana para Chuva de Flechas!");
            return;
        }
        atacante.gastarMana(getCustoMana());
        int dano = 12;
        System.out.println(atacante.getNome() + " usa CHUVA DE FLECHAS (área)!");
        for (Personagem alvo : alvos) {
            System.out.println(" → atingindo " + alvo.getNome() + " por " + dano);
            alvo.receberDano(dano);
        }
    }

    public String getNome() { return "Arco Élfico"; }

    @Override
    public int getCustoMana() { return 15; }

    public boolean podeEquipar(Personagem p) {
        return p.getDestreza() >= 8;
    }
}

