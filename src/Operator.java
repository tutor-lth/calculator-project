enum Operator {
    PLUS("+"), MINUS("-"), MULTIPLY("*"), DIVIDE("/"),
    MOD("%"), POW("^"), SQRT("sqrt");

    private final String symbol;

    Operator(String symbol) {
        this.symbol = symbol;
    }

    public static Operator fromString(String text) {
        for (Operator op : Operator.values()) {
            if (op.symbol.equalsIgnoreCase(text)) {
                return op;
            }
        }
        return null;
    }
}