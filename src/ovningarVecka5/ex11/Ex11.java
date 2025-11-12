package ovningarVecka5.ex11;
/*
En array med 10 inlästa tal finns. Lägg över dessa tal i en annan array så att talen
kommer i omvänd ordning.
 */

import java.util.Arrays;

public class Ex11 {
    static void main(String[] args) {
        int[] originalNum = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] reversedNum = new int[10];


        for (int i = 0; i < originalNum.length; i++) {
            reversedNum[i] = originalNum[originalNum.length - 1 - i];
        }
        System.out.println(" Original array: ");
        for (int num : originalNum) {
            System.out.print(num + " ");
        }
        System.out.println("\nReversed array: ");
        for (int num : reversedNum) {
            System.out.print(num + " ");
        }


        //combined array in order
        int[] part1 = {2, 6, 10, 8, 1};
        int[] part2 = {5, 3, 4, 7, 9};

        int[] combined = new int[part1.length + part2.length];
        System.arraycopy(part1, 0, combined, 0, part1.length);
        System.arraycopy(part2, 0, combined, part1.length, part2.length);

        Arrays.sort(combined);
        System.out.println("Array in ascending order: ");
        for (int number : combined) {
            System.out.print(number + " ");
        }
    }
}
