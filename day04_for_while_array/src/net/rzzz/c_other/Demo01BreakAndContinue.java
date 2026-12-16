package net.rzzz.c_other;

public class Demo01BreakAndContinue {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            if (i==3){
                break;//结束循环
                //continue;//结束本次循环，自动进入下一次循环
            }
            System.out.println("我爱钱"+i);
        }
    }
}
