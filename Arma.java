

import java.util.List;

import efeitos.Personagem;

public interface Arma {
    void atacar(Personagem atacante, Personagem alvo);
    String getNome();
    int getCustoMana();
    boolean podeEquipar(Personagem p);
    // ataque em área (opcional) — implementado apenas por ArcoElfico
    default void atacarArea(Personagem atacante, List<Personagem> alvos) {
        // implementações que não suportam área simplesmente chamam ataque normal no primeiro alvo
        if (!alvos.isEmpty()) atacar(atacante, alvos.get(0));
    }
}
