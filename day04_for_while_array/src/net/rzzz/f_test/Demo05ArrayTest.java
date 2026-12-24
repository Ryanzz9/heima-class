package net.rzzz.f_test;

import java.util.Scanner;

public class Demo05ArrayTest {
    public static void main(String[] args) {
    int[] arr = {11,22,33,44,55,77,88};

   Scanner sc =  new Scanner(System.in);
   int data = sc.nextInt();

        for (int i = 0; i < arr.length; i++) {
            if(data == arr[i]){
                System.out.println(i);
            }
        }
    }
}