package TDD;

public class CalculadoraCientifica extends Calculadora {

    public float sen(float angulo) {
        return (float) Math.sin(Math.toRadians(angulo));
    }

    public float cos(float angulo) {
        return (float) Math.cos(Math.toRadians(angulo));
    }

    public float tg(float angulo) {
        double radianos = Math.toRadians(angulo);

        if (Math.abs(Math.cos(radianos)) < 1e-10) {
            throw new ArithmeticException("Tangente inexistente");
        }

        return (float) Math.tan(radianos);
    }

    public float log(float x) {
        return log(x, 10);
    }

    public float log(float x, float base) {
        if (x <= 0 || base <= 0 || base == 1) {
            throw new IllegalArgumentException("Argumentos inválidos para logaritmo");
        }

        return (float) (Math.log(x) / Math.log(base));
    }

    public float root(float x) throws ComplexRootException {
        return root(x, 2);
    }

    public float root(float x, int indice) throws ComplexRootException {
        if (x < 0) {
            throw new ComplexRootException("Raiz complexa");
        }

        if (indice <= 0) {
            throw new IllegalArgumentException("Indice inválido");
        }

        return (float) Math.pow(x, 1.0 / indice);
    }
}