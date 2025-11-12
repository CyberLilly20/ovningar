package ovningarVecka6.calculator;

public class Calculator {
    private int x, y;
    char operation;

    public void setY(int i) {
        this.y = i;
    }

    public void setX(int i) {
        this.x = i;
    }

    public void setOperation(char c) {
        this.operation = c;
    }

    public double result() {
       return switch (operation) {
            case '+' -> x + y;
            case '-' -> x - y;
            case '*' -> x * y;
            case '/' -> y != 0 ? x / y : Double.NaN;
            default ->Double.NaN;
        };

    }
}
