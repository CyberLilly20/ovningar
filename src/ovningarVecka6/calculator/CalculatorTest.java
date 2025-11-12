package ovningarVecka6.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class CalculatorTest {


    @Test
    public void testOfAddition(){
        Calculator myCalculator = new Calculator();
        myCalculator.setX(4);
        myCalculator.setY(6);
        myCalculator.setOperation('+');
        assertEquals(10,myCalculator.result());
    }
    @Test
    public void testOfSubtraction() {
        Calculator calc = new Calculator();
        calc.setX(10);
        calc.setY(4);
        calc.setOperation('-');
        assertEquals(6, calc.result());
    }

    @Test
    public void testOfMultiplication() {
        Calculator calc = new Calculator();
        calc.setX(3);
        calc.setY(5);
        calc.setOperation('*');
        assertEquals(15, calc.result());
    }

    @Test
    public void testOfDivision() {
        Calculator calc = new Calculator();
        calc.setX(20);
        calc.setY(4);
        calc.setOperation('/');
        assertEquals(5, calc.result());
    }

    @Test
    public void testDivisionByZero() {
        Calculator calc = new Calculator();
        calc.setX(10);
        calc.setY(0);
        calc.setOperation('/');
        assertEquals(Double.NaN, calc.result());
    }

    @Test
    public void testInvalidOperation() {
        Calculator calc = new Calculator();
        calc.setX(5);
        calc.setY(5);
        calc.setOperation('%'); // ogiltig operation
        assertEquals(Double.NaN, calc.result());
    }
}
