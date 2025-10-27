package efeitos;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Batalha {
    private final List<Personagem> timeA;
    private final List<Personagem> timeB;
    private int turno = 1;

    public Batalha(List<Personagem> timeA, List<Personagem> timeB) {
        this.timeA = timeA;
        this.timeB = timeB;
    }

    public void iniciarBatalha() {
        System.out.println("==========================================");
        System.out.println("!!! BATALHA INICIADA !!!");
        System.out.println("Time A: " + timeA.stream().map(Personagem::getNome).collect(Collectors.toList()));
        System.out.println("Time B: " + timeB.stream().map(Personagem::getNome).collect(Collectors.toList()));
        System.out.println("==========================================");

        List<Personagem> todos = new ArrayList<>();
        todos.addAll(timeA);
        todos.addAll(timeB);

        while (true) {
            System.out.println("\n\n##########################################");
            System.out.println("              TURNO " + turno);
            System.out.println("##########################################");

            for (Personagem p : todos) {
                if (p.isMorto()) continue;

                // 1) Processa efeitos (início do turno)
                p.processarEfeitos();
                if (p.isMorto()) {
                    System.out.println(p.getNome() + " foi derrotado pelos efeitos!");
                    continue;
                }

                // 2) Escolhe time inimigo
                List<Personagem> alvos = (timeA.contains(p)) ? timeB : timeA;
                List<Personagem> alvosVivos = alvos.stream().filter(a -> !a.isMorto()).collect(Collectors.toList());
                if (alvosVivos.isEmpty()) {
                    System.out.println("FIM DA BATALHA: Todos os inimigos estão mortos.");
                    anunciarVencedor();
                    return;
                }

                // 3) Se for Arco Élfico e tem mana, usar ataque em área
                if (p.getArmaEquipada() instanceof ArcoElfico) {
                    ArcoElfico arco = (ArcoElfico) p.getArmaEquipada();
                    if (p.getMana() >= arco.getCustoMana()) {
                        arco.atacarArea(p, alvosVivos);
                    } else {
                        // mana insuficiente -> ataque normal no primeiro alvo
                        p.atacar(alvosVivos.get(0));
                    }
                } else {
                    // ataque normal ao primeiro alvo vivo
                    p.atacar(alvosVivos.get(0));
                }

                // 4) turno final do personagem (passivas que ocorrem uma vez por turno)
                p.turnoFinalizado();

                // 5) checar vitória a cada ação importante
                if (verificarVitoria()) {
                    anunciarVencedor();
                    return;
                }
            }

            turno++;
        }
    }

    private boolean verificarVitoria() {
        long vivosA = timeA.stream().filter(p -> !p.isMorto()).count();
        long vivosB = timeB.stream().filter(p -> !p.isMorto()).count();
        return vivosA == 0 || vivosB == 0;
    }

    private void anunciarVencedor() {
        long vivosA = timeA.stream().filter(p -> !p.isMorto()).count();
        long vivosB = timeB.stream().filter(p -> !p.isMorto()).count();
        if (vivosA == 0 && vivosB == 0) {
            System.out.println("EMPATE: todos caíram.");
        } else if (vivosA == 0) {
            System.out.println("\n>>> VITÓRIA DO TIME B! <<<");
        } else if (vivosB == 0) {
            System.out.println("\n>>> VITÓRIA DO TIME A! <<<");
        }
    }
}

