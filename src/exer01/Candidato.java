package exer01;

public class Candidato {
    private double notaTecnica;
    private int ano;
    private String nome;

    public Candidato(double notaTecnica, int ano, String nome) {
        this.notaTecnica = notaTecnica;
        this.ano = ano;
        this.nome = nome;
    }

    public double getNotaTecnica() {
        return notaTecnica;
    }

    public int getAno() {
        return ano;
    }

    public String getNome() {
        return nome;
    }


    @Override
    public String toString() {
        return "Candidato{" +
                "notaTecnica=" + notaTecnica +
                ", ano=" + ano +
                ", nome='" + nome + '\'' +
                '}';
    }
}
