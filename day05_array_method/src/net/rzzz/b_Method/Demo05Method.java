package net.rzzz.b_Method;

public class Demo05Method {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        //传递的是a和b所代表的值,不是a和b变量本身
        method(a, b);
        System.out.println("====================");
        int result = method02();
        System.out.println(result);
    }

    public static void method(int a, int b) {
        int sum = a + b;
        System.out.println("sum = " + sum);
    }

    public static int method02() {
        int a = 10;
        int b = 20;
        int sum = a + b;
        return sum;
    }
}