package net.rzzz.e_array;

import java.util.Random;
import java.util.Scanner;

public class Demo03Array {
    public static void main(String[] args) {
       String[] arr = new String[5];
       arr[0] = "喜洋洋与灰太狼";
        arr[1] = "海绵宝宝";
        arr[2] = "花园宝宝";
        arr[3] = "百变小樱";
        arr[4] = "熊出没";
        System.out.println("-----------------------");

        int[] arr2 = new int[3];
       Scanner sc =  new Scanner(System.in);
/* int datal = sc.nextInt();
arr2[0] = datal;
int data2 = sc.nextInt();
arr2[1] = data2;
int data3 = sc.nextInt();
arr2[2] = data3;*/


        //arr2[0] = sc.nextInt();
//arr2[1] = sc.nextInt();
//arr2[2] = sc.nextInt();


        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }
        System.out.println("-----------------------");


       int[] arr3 =  new int[5];
       Random rd = new Random();

        for (int i = 0; i < arr3.length; i++) {
            arr3[i] = rd.nextInt(100)+1;
        }

        ///获取

        System.out.println(arr3[0]);
        System.out.println(arr3[1]);
        System.out.println(arr3[2]);
        System.out.println(arr3[3]);
        System.out.println(arr3[4]);
    }
}
