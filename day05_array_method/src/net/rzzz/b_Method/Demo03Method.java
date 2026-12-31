package net.rzzz.b_Method;

public class Demo03Method {
    public static void main(String[] args) {
        //赋值调用
        int result = sum();
        System.out.println(result);
        //打印调用
        System.out.println(sum());
    }
    public static int sum() {
        int a = 10;
        int b = 20;
        int sum = a + b;
        return  sum;
    }


}
