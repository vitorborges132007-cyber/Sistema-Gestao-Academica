package TDD;

public class CalculadoraNotas extends Calculadora{
       
    public String checarSituacao(float... notas) throws NotasInsuficientesException {

        if (notas.length < 2) {
            throw new NotasInsuficientesException(
                "Notas insuficientes"
            );
        }

        if (notas.length > 3) {
            throw new IllegalArgumentException(
                "Máximo de três notas"
            );
        }

        for (float nota : notas) {
            if (nota < 0 || nota > 10) {
                throw new IllegalArgumentException(
                    "Nota inválida"
                );
            }
        }

        if (notas.length == 2) {
            boolean primeiraBaixa = notas[0] < 4;
            boolean segundaBaixa = notas[1] < 4;

            if (primeiraBaixa && segundaBaixa) {
                return "REPROVADO";
            }

            if (primeiraBaixa || segundaBaixa) {
                return "RECUPERACAO";
            }

            float necessaria = Math.max(
                4, 18 - notas[0] - notas[1]
            );

            return String.valueOf(necessaria);
        }

        float media = (notas[0] + notas[1] + notas[2]) / 3;

        int notasBaixas = 0;

        for (float nota : notas) {
            if (nota < 4) {
                notasBaixas++;
            }
        }

        if (media >= 6 && notasBaixas == 0) {
            return "APROVADO";
        }

        if (media >= 4 && notasBaixas == 0) {
            return "RECUPERACAO";
        }

        if (media >= 6 && notasBaixas == 1) {
            return "RECUPERACAO";
        }

        return "REPROVADO";
    }
}
