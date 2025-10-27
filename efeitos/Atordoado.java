package efeitos;

public class Atordoado implements StatusEffect {
    private int turnosRestantes = 1;

    @Override
    public void aplicar(Personagem alvo) {
        if (turnosRestantes > 0) {
            System.out.println("💫 " + alvo.getNome() + " está ATORDOADO e pode perder o turno.");
            alvo.setAtordoado(true);
            turnosRestantes--;
        } else {
            alvo.setAtordoado(false);
        }
    }

    @Override
    public boolean estaAtivo() {
        return turnosRestantes > 0;
    }

    @Override
    public String getDescricao() {
        return "Atordoado (" + turnosRestantes + " turnos)";
    }
}

