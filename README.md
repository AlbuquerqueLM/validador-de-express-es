# Validador de Expressões


Praticamente toda vez em que eu precisava validar expressões matemáticas ou lógicas, acabava com código complexo cheio de if-else. Queria uma forma sistemática de verificar se uma expressão estava bem formada e depois avaliá-la corretamente. Precisava entender como parsers funcionam por baixo dos panos.
Decidi desenvolver um validador de expressões que usa pilha para verificar parênteses e operadores, e depois avalia a expressão usando uma árvore sintática. É uma forma elegante de processar expressões matemáticas e lógicas de forma segura e correta.

## O Conceito Técnico

O projeto demonstra conceitos fundamentais de parsing:

- **Stack (Pilha)**: Uso de pilha para validação de parênteses e precedência
- **Árvore Sintática**: Construção de árvore para representar a expressão
- **Shunting Yard Algorithm**: Algoritmo para converter notação infixa em pós-fixa
- **Expression Evaluation**: Avaliação segura de expressões matemáticas

## Syntax

```java
ExpressionValidator validator = new ExpressionValidator();

// Validar expressão
if (validator.isValid("(2 + 3) * 4")) {
    // Avaliar expressão
    double result = validator.evaluate("(2 + 3) * 4");
    System.out.println("Resultado: " + result);
}
```

## Estrutura

- `ExpressionValidator.java`: Implementação principal do validador
- `examples/`: Exemplos práticos de uso
- `tests/`: Testes unitários



