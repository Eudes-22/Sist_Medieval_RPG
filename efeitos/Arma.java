package efeitos;

import java.util.List;

public interface Arma {

    void atacarArea(Personagem atacante, List<Personagem> alvos);

    String getNome();

    int getCustoMana();

    boolean podeEquipar(Personagem p);

    void atacar(Personagem atacante, Personagem alvo);

}
