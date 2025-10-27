package efeitos;

import java.util.ArrayList;
import java.util.List;

public abstract class Personagem {
    protected String nome;
    protected int forca, destreza, inteligencia;
    protected int vida, mana;
    protected Arma arma;
    protected List<StatusEffect> efeitos = new ArrayList<>();
    private boolean atordoado = false;

    public Personagem(String nome) { this.nome = nome; }

    public void equiparArma(Arma arma) {
        if (arma == null) {
            System.out.println(nome + ": arma inválida.");
            return;
        }
        if (!arma.podeEquipar(this)) {
            System.out.println(nome + " NÃO pode equipar " + arma.getNome() + " (atributos insuficientes).");
            return;
        }
        this.arma = arma;
        System.out.println(nome + " equipou " + arma.getNome());
    }

    public void atacar(Personagem alvo) {
        if (isAtordoado()) {
            System.out.println(nome + " está atordoado e perde o turno!");
            setAtordoado(false); // efeito consumido ao perder o turno
            return;
        }

        if (arma == null) {
            System.out.println(nome + " não tem arma equipada!");
            return;
        }
        arma.atacar(this, alvo);
    }

    public void receberDano(int dano) {
        int danoFinal = modificarDanoRecebido(dano);
        vida -= danoFinal;
        if (vida < 0) vida = 0;
        System.out.println(nome + " recebeu " + danoFinal + " de dano. (Vida: " + vida + ")");
    }

    // Override para passivas específicas
    protected int modificarDanoRecebido(int dano) {
        return dano;
    }

    public void adicionarEfeito(StatusEffect efeito) {
        efeitos.add(efeito);
        System.out.println(nome + " agora sofre: " + efeito.getDescricao());
    }

    public void processarEfeitos() {
        if (!efeitos.isEmpty()) System.out.println("Processando efeitos de " + nome + "...");
        // aplica efeitos e remove inativos
        efeitos.removeIf(e -> {
            e.aplicar(this);
            return !e.estaAtivo();
        });
    }

    // chamado ao fim do turno do personagem (por exemplo para regens)
    public void turnoFinalizado() {
        // padrão: nada
    }

    public boolean estaVivo() { return vida > 0; }
    public boolean isMorto() { return vida <= 0; }

    // controle de atordoamento usado por Atordoado
    public void setAtordoado(boolean v) { this.atordoado = v; }
    public boolean isAtordoado() { return atordoado; }

    public Arma getArmaEquipada() { return arma; }
    public String getNome() { return nome; }
    public int getForca() { return forca; }
    public int getDestreza() { return destreza; }
    public int getInteligencia() { return inteligencia; }
    public int getMana() { return mana; }

    public void gastarMana(int qtd) {
        mana -= qtd;
        if (mana < 0) mana = 0;
    }
}

