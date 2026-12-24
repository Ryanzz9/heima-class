package net.rzzz.e_array;

public class Demo05Array {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = new int[3];
        //将arr1数组0索引上的元素放到arr2数组的0索引上
        arr2[0] = arr1[0];
        arr2[1] = arr1[1];
        arr2[2] = arr1[2];
        System.out.println(arr2[0]);
        System.out.println(arr2[1]);
        System.out.println(arr2[2]);
    }

}
