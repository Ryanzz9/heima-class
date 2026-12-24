package net.rzzz.f_test;

import java.util.Scanner;

public class Demo03ArrayTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. 输入人数并做基本校验
        int n;
        while (true) {
            System.out.print("请输入学员人数：");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                sc.nextLine();          // 吃掉 nextInt 留下的换行符
                if (n > 0) {
                    break;
                }
                System.out.println("人数必须大于 0，请重新输入！");
            } else {
                System.out.println("请输入合法的整数！");
                sc.nextLine();          // 清掉非法输入
            }
        }

        // 2. 按人数创建数组
        String[] arr = new String[n];

        // 3. 循环录入（用 nextLine，支持带空格的姓名）
        for (int i = 0; i < arr.length; i++) {
            System.out.print("请输入第 " + (i + 1) + " 位学员姓名：");
            arr[i] = sc.nextLine();
        }

        // 4. 遍历显示（普通 for 循环）
        System.out.println("\n===== 本组学员名单 =====");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("第 " + (i + 1) + " 位：" + arr[i]);
        }

        sc.close();   // 关闭 Scanner，释放资源
    }
}