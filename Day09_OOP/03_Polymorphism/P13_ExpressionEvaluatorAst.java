public class P13_ExpressionEvaluatorAst {
    interface ExprNode {
        int evaluate();
    }

    static class NumberNode implements ExprNode {
        private final int value;

        NumberNode(int value) {
            this.value = value;
        }

        @Override
        public int evaluate() {
            return value;
        }
    }

    static class AddNode implements ExprNode {
        private final ExprNode left, right;

        AddNode(ExprNode left, ExprNode right) {
            this.left = left;
            this.right = right;
        }

        @Override
        public int evaluate() {
            return left.evaluate() + right.evaluate();
        }
    }

    static class MultiplyNode implements ExprNode {
        private final ExprNode left, right;

        MultiplyNode(ExprNode left, ExprNode right) {
            this.left = left;
            this.right = right;
        }

        @Override
        public int evaluate() {
            return left.evaluate() * right.evaluate();
        }
    }

    public static void main(String[] args) {
        // (3 + 4) * 5
        ExprNode expr = new MultiplyNode(
                new AddNode(new NumberNode(3), new NumberNode(4)),
                new NumberNode(5));
        System.out.println("(3 + 4) * 5 = " + expr.evaluate());
    }
}
