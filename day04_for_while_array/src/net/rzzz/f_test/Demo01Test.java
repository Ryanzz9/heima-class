package net.rzzz.f_test;

public class Demo01Test {
    public static void main(String[] args) {
        int[] arr2 = {5, 4, 6, 5, 4, 7};
        int max = arr2[0];

        for (int i = 0; i < arr2.length; i++) {
            if (max < arr2[i]){
                max = arr2[i];
            }
        }
        System.out.println(max);
    }
}



