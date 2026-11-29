package Liuyi;

import java.util.Scanner;

public class DigitCounter {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.println("请输入一个正整数");
        int number= input.nextInt();
        if (number<=0){
            System.out.println("请输入正整数！");
            input.close();
            return;
        }//判断输入数字是否是正整数

        //定义了一个整型数组counts用于存储0-9每个数字出现的次数。counts[0]--存放0出现的次数，counts[1]--存放1出现的次数...
        int[] counts=new int[10];
        int temp=number;//用于存放处理后的数字

        int length=String.valueOf(number).length();//获取输入数字的位数

        for (int i=0;i<length;i++){//遍历数字中的每一位
            int digit=temp%10;//去除最后一位数字
            counts[digit]++;//取到的对应数字计数+1
            temp=temp/10;//去掉了数字的最后一位
        }

        System.out.println("数字"+number+"中个数字出现的次数：");
        for (int i=0;i<10;i++){
            System.out.println(i+"出现了"+counts[i]+"次");
        }
    }
}
