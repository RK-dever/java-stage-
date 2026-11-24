import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    static void main(String[] args){


        Random r = new Random();
        int answer = r.nextInt(100) + 1;

        for (int i = 1; i<=100; i++){
            Scanner sc = new Scanner(System.in);
            System.out.print("请在1~100中随便猜个数：");
            int guess = sc.nextInt();
            if (guess>100){
                System.out.println("请在1~100之间猜哦");
            }else if (guess<1){
                System.out.println("请在1~100之间猜哦");
            }else if (guess<answer){
                System.out.println("您猜的数太小啦！");
            }else if (guess>answer){
                System.out.println("您猜的数太大啦！");
            }else{
                System.out.println("猜对啦！");
                break;
            }


        }




    }
}
