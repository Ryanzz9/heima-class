package net.rzzz.d_random;

import java.util.Random;
import java.util.Scanner;

public class Demo02Random {
    public static void main(String[] args) {
        //1.创建Scanner对象,调用nextInt,录入一个整数,代表猜的数 scNumber
        Scanner sc = new Scanner(System.in);

        //2.创建Random对象，调用nextInt，随机一个数，代表被猜的数rdNumber
        Random rd = new Random();
        int rdNumber = rd.nextInt(100) + 1;

        while (true){
            int scNumber = sc.nextInt();
            //3.比较scNumber和rdNumber，如果scNumber大于rdNumber，输出"猜大了"
            if (scNumber > rdNumber) {
                System.out.println("猜大了");
                //4.如果scNumber小于rdNumber,输出"猜小了"1
            } else if (scNumber < rdNumber) {
                System.out.println("猜小了");
            } else {
                //5.如果相等，输出"猜对了"
                System.out.println("猜对了");
                break;
        }

        }
    }
}
