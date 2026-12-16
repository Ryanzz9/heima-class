package net.rzzz.b_while;

public class Demo04_While {
    public static void main(String[] args) {
        int i = 1;
        int count = 0;
        while (i <= 100) {
            if (i % 2 == 0) {
                count++;
            }
            i++;
        }
        System.out.println(count);
    }
}
