import java.util.*;

/**
 * Validador e avaliador de expressões matemáticas e lógicas.
 * Usa pilha para validação e árvore sintática para avaliação.
 */
public class ExpressionValidator {
    private static final Set<Character> OPERATORS = Set.of('+', '-', '*', '/', '^');
    private static final Map<Character, Integer> PRECEDENCE = Map.of(
        '+', 1,
        '-', 1,
        '*', 2,
        '/', 2,
        '^', 3
    );

    /**
     * Valida se uma expressão está bem formada.
     * 
     * @param expression Expressão a ser validada
     * @return true se a expressão é válida, false caso contrário
     */
    public boolean isValid(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return false;
        }

        String expr = expression.replaceAll("\\s+", "");
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty() || stack.pop() != '(') {
                    return false;
                }
            } else if (OPERATORS.contains(c)) {
                // Verificar se não está no início ou fim
                if (i == 0 || i == expr.length() - 1) {
                    return false;
                }
                // Verificar se não há dois operadores consecutivos
                if (i > 0 && OPERATORS.contains(expr.charAt(i - 1))) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    /**
     * Avalia uma expressão matemática e retorna o resultado.
     * 
     * @param expression Expressão a ser avaliada
     * @return Resultado da expressão
     * @throws IllegalArgumentException se a expressão é inválida
     */
    public double evaluate(String expression) {
        if (!isValid(expression)) {
            throw new IllegalArgumentException("Expressão inválida: " + expression);
        }

        String expr = expression.replaceAll("\\s+", "");
        List<String> postfix = infixToPostfix(expr);
        return evaluatePostfix(postfix);
    }

    /**
     * Converte notação infixa para pós-fixa usando o algoritmo Shunting Yard.
     */
    private List<String> infixToPostfix(String expression) {
        List<String> output = new ArrayList<>();
        Stack<Character> operators = new Stack<>();

        int i = 0;
        while (i < expression.length()) {
            char c = expression.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                // Ler número completo
                StringBuilder num = new StringBuilder();
                while (i < expression.length() && 
                       (Character.isDigit(expression.charAt(i)) || 
                        expression.charAt(i) == '.')) {
                    num.append(expression.charAt(i));
                    i++;
                }
                output.add(num.toString());
                continue;
            } else if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    output.add(String.valueOf(operators.pop()));
                }
                operators.pop(); // Remover '('
            } else if (OPERATORS.contains(c)) {
                while (!operators.isEmpty() && 
                       operators.peek() != '(' &&
                       PRECEDENCE.getOrDefault(operators.peek(), 0) >= 
                       PRECEDENCE.getOrDefault(c, 0)) {
                    output.add(String.valueOf(operators.pop()));
                }
                operators.push(c);
            }

            i++;
        }

        while (!operators.isEmpty()) {
            output.add(String.valueOf(operators.pop()));
        }

        return output;
    }

    /**
     * Avalia uma expressão em notação pós-fixa.
     */
    private double evaluatePostfix(List<String> postfix) {
        Stack<Double> stack = new Stack<>();

        for (String token : postfix) {
            if (token.length() == 1 && OPERATORS.contains(token.charAt(0))) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Expressão inválida");
                }

                double b = stack.pop();
                double a = stack.pop();
                double result = applyOperator(token.charAt(0), a, b);
                stack.push(result);
            } else {
                try {
                    stack.push(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Token inválido: " + token);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Expressão inválida");
        }

        return stack.pop();
    }

    /**
     * Aplica um operador a dois operandos.
     */
    private double applyOperator(char op, double a, double b) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> {
                if (b == 0) {
                    throw new ArithmeticException("Divisão por zero");
                }
                yield a / b;
            }
            case '^' -> Math.pow(a, b);
            default -> throw new IllegalArgumentException("Operador desconhecido: " + op);
        };
    }

    /**
     * Valida e retorna informações sobre a expressão.
     */
    public ValidationResult validate(String expression) {
        boolean valid = isValid(expression);
        String error = null;

        if (!valid) {
            if (expression == null || expression.trim().isEmpty()) {
                error = "Expressão vazia";
            } else {
                error = "Expressão mal formada";
            }
        }

        return new ValidationResult(valid, error);
    }

    /**
     * Resultado da validação.
     */
    public static class ValidationResult {
        private final boolean valid;
        private final String error;

        public ValidationResult(boolean valid, String error) {
            this.valid = valid;
            this.error = error;
        }

        public boolean isValid() {
            return valid;
        }

        public String getError() {
            return error;
        }
    }
}

