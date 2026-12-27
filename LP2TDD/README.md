# Prática 04 – Testes Unitários com assert e TDD

## 1. Objetivo

Desenvolver e testar as classes CalculadoraCientifica e CalculadoraNotas, utilizando testes unitários com assert, tratamento de exceções e a metodologia TDD (Test-Driven Development).

## 2. Calculadora Científica

### Cenários de teste

- Verificar o cálculo do seno de 30 graus.
- Verificar o cálculo do cosseno de 60 graus.
- Verificar o cálculo da tangente de 45 graus.
- Testar a tangente de 90 graus, verificando o lançamento de ArithmeticException.
- Testar o logaritmo na base 10.
- Testar o logaritmo em uma base diferente de 10.
- Verificar o lançamento de IllegalArgumentException para logaritmo de número negativo.
- Testar a raiz quadrada de 9.
- Testar a raiz cúbica de 8.
- Verificar o lançamento de ComplexRootException para raiz de número negativo.

## 3. Calculadora de Notas

### Cenários de teste

**Com três notas:**
- Verificar aprovação com notas 8, 7 e 9.
- Verificar aprovação com média exatamente 6.
- Verificar recuperação com média exatamente 4.
- Verificar recuperação quando uma nota é inferior a 4 e a média é superior a 6.
- Verificar reprovação quando duas notas são inferiores a 4.
- Verificar reprovação quando a média é inferior a 4.

**Com duas notas:**
- Calcular a terceira nota necessária para aprovação.
- Verificar o resultado 5.0 para as notas 6 e 7.
- Verificar o limite mínimo de 4.0 para as notas 9 e 9.
- Verificar o limite máximo de 10.0 para as notas 4 e 4.
- Verificar recuperação quando uma das notas é inferior a 4.
- Verificar reprovação quando as duas notas são inferiores a 4.

**Validação e exceções:**
- Verificar o lançamento de IllegalArgumentException para nota acima de 10.
- Verificar o lançamento de IllegalArgumentException para mais de três notas.
- Verificar o lançamento de NotasInsuficientesException quando apenas uma nota é informada.
- Verificar o lançamento de NotasInsuficientesException quando nenhuma nota é informada.

## 4. Exceções personalizadas

Foram implementadas duas exceções:

- ComplexRootException: utilizada quando é solicitada a raiz de um número negativo.
- NotasInsuficientesException: utilizada quando a quantidade de notas informadas é insuficiente.

## 5. Metodologia TDD

O desenvolvimento utiliza a metodologia Test-Driven Development (TDD), baseada em três etapas:

1. RED: escrever os testes e verificar sua falha.
2. GREEN: implementar o código necessário para passar nos testes.
3. REFACTOR: melhorar e organizar o código sem alterar os resultados esperados.

Foram utilizados assert para verificar os resultados dos métodos e try-catch para testar as exceções esperadas.

## 6. Execução

Para compilar os arquivos:

```bash
javac -encoding UTF-8 TDD/*.java
```

Para executar os testes com os asserts habilitados:

```bash
java -ea TDD.TesteCalculadoras
```