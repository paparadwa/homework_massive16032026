import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //task 1
        int[] arrInt = new int[]{1, 2, 3};
        float[] arrFlo = new float[]{1.57f, 7.654f, 9.986f};
        char[] arrChar = new char[]{'a', 'b', 'c'};
        //task 2
        System.out.println("------------Задание №2------------");
        for (int i = 0; i < arrInt.length; i++) {
            if(i == arrInt.length - 1){
                System.out.println(arrInt[i]);
            } else {
                System.out.print(arrInt[i] + ", ");
            }
        }
        for (int i = 0; i < arrFlo.length; i++) {
            if(i == arrFlo.length - 1){
                System.out.println(arrFlo[i]);
            } else {
                System.out.print(arrFlo[i] + ", ");
            }
        }
        for (int i = 0; i < arrChar.length; i++) {
            if(i == arrChar.length - 1){
                System.out.println(arrChar[i]);
            } else {
                System.out.print(arrChar[i] + ", ");
            }
        }
        //task 3
        System.out.println("------------Задание №3------------");
        for (int i = arrInt.length - 1; i >= 0; i--) {
            if(i == 0){
                System.out.println(arrInt[i]);
            } else {
                System.out.print(arrInt[i] + ", ");
            }
        }
        for (int i = arrFlo.length - 1; i >= 0; i--) {
            if(i == 0){
                System.out.println(arrFlo[i]);
            } else {
                System.out.print(arrFlo[i] + ", ");
            }
        }
        for (int i = arrChar.length - 1; i >= 0; i--) {
            if(i == 0){
                System.out.println(arrChar[i]);
            } else {
                System.out.print(arrChar[i] + ", ");
            }
        }
        //task 4
        System.out.println("------------Задание №4------------");
        for (int i = 0; i < arrInt.length; i++){
            if (arrInt[i] % 2 != 0){
                arrInt[i] += 1;
            }
        }
        System.out.println(Arrays.toString(arrInt));
    }
}