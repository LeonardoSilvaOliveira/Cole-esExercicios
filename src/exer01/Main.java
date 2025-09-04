package exer01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Candidato> listaCandidato = new ArrayList<>();
        listaCandidato.add(new Candidato(6.5, 12, "leleo"));
        listaCandidato.add(new Candidato(9.7, 5, "Vitor"));
        listaCandidato.add(new Candidato(7, 12, "Davi"));
        listaCandidato.add(new Candidato(9.7, 20, "Augusto"));

        //Criterio de ordenação
       Comparator<Candidato> avaliacao = Comparator.comparing(Candidato::getNotaTecnica).
               thenComparing(Candidato::getAno).reversed().
               thenComparing(Candidato::getNome);

       //Aplicar o criterio de ordenação
        listaCandidato.sort(avaliacao);

        //Lista de candidato após aplicar o criterio de ordenação
        listaCandidato.forEach(candidato -> System.out.println(candidato));






    }
}
