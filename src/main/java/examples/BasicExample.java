/**
 * Exemplo básico de uso do ExpressionValidator.
 */
public class BasicExample {
    public static void main(String[] args) {
        System.out.println("=== Exemplo: Validador de Expressões ===\n");

        ExpressionValidator validator = new ExpressionValidator();

        // Testar validação
        System.out.println("--- Validação de Expressões ---\n");
        String[] expressions = {
            "(2 + 3) * 4",
            "2 + 3 * 4",
            "((2 + 3) * 4",
            "2 + * 3",
            "2 + 3",
            ""
        };

        for (String expr : expressions) {
            ExpressionValidator.ValidationResult result = validator.validate(expr);
            System.out.println("Expressão: \"" + expr + "\"");
            System.out.println("  Válida: " + result.isValid());
            if (!result.isValid()) {
                System.out.println("  Erro: " + result.getError());
            }
            System.out.println();
        }

        // Testar avaliação
        System.out.println("--- Avaliação de Expressões ---\n");
        String[] validExpressions = {
            "2 + 3",
            "2 + 3 * 4",
            "(2 + 3) * 4",
            "10 / 2",
            "2 ^ 3",
            "2 + 3 - 1"
        };

        for (String expr : validExpressions) {
            try {
                double result = validator.evaluate(expr);
                System.out.println(expr + " = " + result);
            } catch (Exception e) {
                System.out.println(expr + " -> Erro: " + e.getMessage());
            }
        }
    }
}

