package efeitos;

public class Sangramento implements StatusEffect {
    private int turnosRestantes = 3;
    private final int danoPorTurno = 5;

    @Override
    public void aplicar(Personagem alvo) {
        if (turnosRestantes > 0) {
            System.out.println("🩸 " + alvo.getNome() + " sofre " + danoPorTurno + " de Sangramento.");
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
        return "Sangramento (" + turnosRestantes + " turnos)";
    }
}

