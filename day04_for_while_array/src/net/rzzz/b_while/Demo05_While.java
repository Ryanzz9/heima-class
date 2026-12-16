package net.rzzz.b_while;

public class Demo05_While {
    public static void main(String[] args) {

        int count = 0;
        int mountain = 8844430;
        //比较时的类型转换规则
        //while (paper <= 8844430)
        //// 等价于
        //while (paper <= 8844430.0)   // int 8844430 自动转成 double
        double paper = 0.1;
        while (paper <= 8844430) {
            paper = paper+paper;
            count++;
        }
        System.out.println(count);
    }
}
