public class Operator{
    private String value;
    private int precedence;
    private boolean isLeft;
    

    public Operator(String value) {
        this.value = value;
        switch (value) {
            case "||":
                precedence = 0;
                isLeft = true;
                break;

            case "&&":
                precedence = 1;
                isLeft = true;
                break;

            case "==":
            case "!=":
                precedence = 2;
                isLeft = true;
                break;

            case "<":
            case "<=":
            case ">":
            case ">=":
                precedence = 3;
                isLeft = true;
                break;

            case "+":
            case "-":
                precedence = 4;
                isLeft = true;
                break;

            case "*":
            case "/":
            case "%":
                precedence = 5;
                isLeft = true;
                break;

            case "^":
                precedence = 6;
                isLeft = false;
                break;

            case "!":
                precedence = 7;
                isLeft = false;
                break;

            default:
                throw new IllegalArgumentException("Invalid operator: " + value);
        }
    }

    public String getValue() {
        return value;
    }

    public int getPrecedence() {
        return precedence;
    }

    public boolean isLeft() {
        return isLeft;
        
    }
}