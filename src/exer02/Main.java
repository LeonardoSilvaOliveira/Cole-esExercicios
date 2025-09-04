package exer02;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Aluno>turmaBD = new HashSet<>();
        turmaBD.add(new Aluno(10, "Leleo", "BD"));
        turmaBD.add(new Aluno(12, "Davi", "BD"));
        turmaBD.add(new Aluno(10, "Vitor", "BD"));

        Set<Aluno> turmaED =new HashSet<>();
        turmaED.add(new Aluno(20, "Augusto", "SI"));
        turmaED.add(new Aluno(30, "Augusto", "SI"));




        turmaBD.forEach(aluno -> System.out.println(aluno));
    }
}
