package ovningarVecka1.ex11to20;
/*
15.Skapa ett program som sparar två tal i variabler och avgör och skriver ut om det första
talet är jämnt delbart med det andra talet
 */

public class Ex15 {
    static void main(String[] args) {
        int num1 = 100;
        int num2 = 50;

        if (num2 != 0 && num1 % num2 == 0) {
            System.out.println(num1 + " är jämnt delbart med det andra talet");
        } else {
            System.out.println(num1 + " är INTE jämnt delbart med det andra talet");
        }
    }
}
