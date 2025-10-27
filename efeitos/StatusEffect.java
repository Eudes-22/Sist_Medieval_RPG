package efeitos;

public interface StatusEffect {
    void aplicar(Personagem alvo);          // aplica efeito neste turno (ex.: causar dano)
    boolean estaAtivo();                    // permanece ativo enquanto true
    String getDescricao();
}

