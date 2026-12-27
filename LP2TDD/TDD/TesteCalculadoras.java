package TDD;

public class TesteCalculadoras {

    static void testarCientifica() {
        CalculadoraCientifica calc = new CalculadoraCientifica();

        assert Math.abs(calc.sen(30) - 0.5) < 0.001;
        assert Math.abs(calc.cos(60) - 0.5) < 0.001;
        assert Math.abs(calc.tg(45) - 1) < 0.001;

        assert Math.abs(calc.log(100) - 2) < 0.001;
        assert Math.abs(calc.log(8, 2) - 3) < 0.001;

        try {
            assert Math.abs(calc.root(9) - 3) < 0.001;
            assert Math.abs(calc.root(8, 3) - 2) < 0.001;
        } catch (ComplexRootException e) {
            assert false : "Não deveria ocorrer exceção para raízes positivas";
        }
        
        try {
            calc.tg(90);
            assert false : "Deveria lançar ArithmeticException";
        } catch (ArithmeticException e) {
            assert true;
        }

        try {
            calc.log(-1);
            assert false : "Deveria lançar IllegalArgumentException";
        } catch (IllegalArgumentException e) {
            assert true;
        }

        try {
            calc.root(-9);
            assert false : "Deveria lançar ComplexRootException";
        } catch (ComplexRootException e) {
            assert true;
        }
    }

    static void testarNotas() throws NotasInsuficientesException {
        CalculadoraNotas calc = new CalculadoraNotas();

        // Três notas
        assert calc.checarSituacao(8, 7, 9).equals("APROVADO");
        assert calc.checarSituacao(6, 6, 6).equals("APROVADO");
        assert calc.checarSituacao(4, 4, 4).equals("RECUPERACAO");
        assert calc.checarSituacao(3, 8, 8).equals("RECUPERACAO");
        assert calc.checarSituacao(3, 3, 9).equals("REPROVADO");
        assert calc.checarSituacao(2, 3, 4).equals("REPROVADO");

        // Duas notas
        assert calc.checarSituacao(6, 7).equals("5.0");
        assert calc.checarSituacao(9, 9).equals("4.0");
        assert calc.checarSituacao(8, 8).equals("4.0");
        assert calc.checarSituacao(4, 4).equals("10.0");
        assert calc.checarSituacao(3, 8).equals("RECUPERACAO");
        assert calc.checarSituacao(3, 2).equals("REPROVADO");

        // Notas inválidas
        try {
            calc.checarSituacao(11, 5, 6);
            assert false : "Deveria lançar IllegalArgumentException";
        } catch (IllegalArgumentException e) {
            assert true;
        }

        try {
            calc.checarSituacao(5, 6, 7, 8);
            assert false : "Deveria lançar IllegalArgumentException";
        } catch (IllegalArgumentException e) {
            assert true;
        }

        // Uma nota
        try {
            calc.checarSituacao(8);
            assert false : "Deveria lançar NotasInsuficientesException";
        } catch (NotasInsuficientesException e) {
            assert true;
        }

        // Nenhuma nota
        try {
            calc.checarSituacao();
            assert false : "Deveria lançar NotasInsuficientesException";
        } catch (NotasInsuficientesException e) {
            assert true;
        }
    }

    public static void main(String[] args)
            throws NotasInsuficientesException {

        testarCientifica();
        System.out.println("Testes da Calculadora Científica passaram!");

        testarNotas();
        System.out.println("Testes da Calculadora de Notas passaram!");

        System.out.println("Todos os testes passaram!");
    }
}
