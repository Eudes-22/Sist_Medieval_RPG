package efeitos;

import java.util.List;

public class AdagaSombria implements Arma {
    public void atacar(Personagem atacante, Personagem alvo) {
        int danoBase = 10;
        int dano = danoBase;

        // "Desprevenido" simples: se alvo estiver atordoado, recebe dano triplo
        if (alvo.isAtordoado()) {
            dano = danoBase * 3;
            System.out.println(atacante.getNome() + " usa Ataque Furtivo! Dano triplo (" + dano + ")");
        } else {
            System.out.println(atacante.getNome() + " ataca com Adaga Sombria causando " + dano);
        }
        alvo.receberDano(dano);
    }

    public String getNome() { return "Adaga Sombria"; }

    public int getCustoMana() { return 10; }

    public boolean podeEquipar(Personagem p) {
        return p.getDestreza() >= 12;
    }

    @Override
    public void atacarArea(Personagem atacante, List<Personagem> alvos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atacarArea'");
    }
}

