package net.rzzz.f_test;

import java.util.Random;

public class Demo02ArrayTest {
    public static void main(String[] args) {
//        1.定义一个变量count用来统计个数
        int count = 0;
//        2.定义一个数组，用来存储随机出来的50个数
        int [] arr = new int [50];
//        3.创建Random对象
        Random r = new Random();
//        4.循环随机50个整数存储到数组中
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(101);
        }
//        5.遍历数组，如果符合条件，count++
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 3 == 0 && arr[i] % 5 ==0 && arr[i] % 7 !=0){
                count ++;
            }
        }
        System.out.println("count = " + count);
//        6.输出count
    }
}



