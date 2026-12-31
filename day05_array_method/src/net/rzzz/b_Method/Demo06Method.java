package net.rzzz.b_Method;

public class Demo06Method {
    public static void main(String[] args) {
        method();
       String  result = method02();
        System.out.println(result);
    }

    //method (1) ;
    public static void method() {
        return;
    }

    public static String method02() {
        int a = 10;
        if (a % 2 == 0) {
            return "偶数";
        } else {
            return "奇数";
        }
    }
}