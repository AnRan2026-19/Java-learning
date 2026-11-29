import java.util.Scanner;

public class j {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String password;
        final String CORRECT_PASSWORD="123456";//设定正确密码为123456
        System.out.println("请进行密码验证");
        //使用do-while循环可以让循环体至少循环一次，至少要输入一次密码
        do {
            System.out.println("请输入密码");
            password= input.next();

            if (!password.equals(CORRECT_PASSWORD)){//如果输入错误
                System.out.println("密码错误，请重新输入");
            }
        }while (!password.equals(CORRECT_PASSWORD));//当密码不正确时，将会一直循环
        System.out.println("密码正确，验证通过");
        input.close();
    }
}
