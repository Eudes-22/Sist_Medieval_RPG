package efeitos;

public class Queimadura implements StatusEffect {
    private int turnosRestantes = 2;
    private final int danoPorTurno = 10;

    @Override
    public void aplicar(Personagem alvo) {
        if (turnosRestantes > 0) {
            System.out.println("🔥 " + alvo.getNome() + " sofre " + danoPorTurno + " de Queimadura.");
            alvo.receberDano(danoPorTurno);
            turnosRestantes--;
        }
    }

    @Override
    public boolean estaAtivo() {
        return turnosRestantes > 0;
    }

    @Override
    public String getDescricao() {
        return "Queimadura (" + turnosRestantes + " turnos)";
    }
}

