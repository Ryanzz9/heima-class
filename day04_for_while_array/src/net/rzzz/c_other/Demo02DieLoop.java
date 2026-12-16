package net.rzzz.c_other;

public class Demo02DieLoop {
    public static void main(String[] args) {
        for (int i = 0; i < 10;) {
            System.out.println(i);
        }


        int count = 0;
        while (true){
            count ++;
            System.out.println(count);
        }
    }
}
