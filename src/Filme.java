// Nome: Caio Augusto Vicente da Cruz
// RA: 1261936785

public class Filme {

    String titulo;
    String diretor;
    int anoLancamento;
    int duracao;
    double nota;

    String duracaoFormatada() {
        int horas = duracao / 60;
        int minutos = duracao % 60;
        return horas + "h " + minutos + "m";
    }

    boolean recomendado() {
        return nota >= 7.0;
    }

    void exibirDetalhes() {
        System.out.println("Título: " + titulo + " (" + anoLancamento + ")");
        System.out.println("Diretor: " + diretor);
        System.out.println("Duração: " + duracaoFormatada());
        System.out.println("Nota: " + nota);
        if (recomendado()) {
            System.out.println("Recomendado: SIM");
        } else {
            System.out.println("Recomendado: NÃO");
        }
    }
}
