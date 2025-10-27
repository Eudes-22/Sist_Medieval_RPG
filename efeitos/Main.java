package efeitos;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Guerreiro g1 = new Guerreiro("Thorin");
        Arqueiro a1 = new Arqueiro("Legolas");
        Mago m1 = new Mago("Merlin");

        Guerreiro g2 = new Guerreiro("Bjorn");
        Arqueiro a2 = new Arqueiro("Sylvan");
        Mago m2 = new Mago("Gandalf");

        // equipar armas (cada personagem tenta equipar; se não tiver requisito, será negado)
        g1.equiparArma(new EspadaLonga());
        a1.equiparArma(new ArcoElfico());
        m1.equiparArma(new CajadoArcano());

        g2.equiparArma(new MachadoDeGuerra());
        a2.equiparArma(new AdagaSombria());
        m2.equiparArma(new CajadoArcano());

        List<Personagem> timeA = Arrays.asList(g1, a1, m1);
        List<Personagem> timeB = Arrays.asList(g2, a2, m2);

        Batalha batalha = new Batalha(timeA, timeB);
        batalha.iniciarBatalha();
    }
}

