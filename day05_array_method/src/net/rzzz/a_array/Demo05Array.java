package net.rzzz.a_array;

//数组合并
public class Demo05Array {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3};
        int[] arr2 = {4,5,6};

        int[] arr3 = new int [arr1.length+ arr2.length];

        for (int i = 0; i < arr1.length; i++) {
            arr3[i] = arr1[i];
        }


        for (int i = 0; i < arr2.length; i++) {
            arr3[arr2.length+i] = arr2[i];
            /*
             i = 0;arr3[3+0] = arr2[0]
             i = 1;arr3[3+1] = arr2[1]
             i = 2;arr3[3+2] = arr2[2]
            */
        }

        for (int i = 0; i < arr3.length; i++) {
            System.out.println(arr3[i]);
        }
    }

    }

