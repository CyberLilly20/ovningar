package ovningarVecka5;
/*
En array med 50 inlästa tal finns.
 Fördubbla värdet på talen på varje plats i arrayn.
 */

public class Array50Tal {
    static void main(String[] args) {
        int[] num = new int[50];

        for (int i = 0; i < num.length; i++) {
            num[i] = i + 1;
        }
        for (int i = 0; i < num.length; i++) {
            num[i] *= 2;
        }
        for (int i = 0; i < num.length; i++) {
            System.out.println("Plats " + i + ": " + num[i]);
        }
    }
}
