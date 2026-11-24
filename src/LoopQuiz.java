import java.util.Scanner;

public class LoopQuiz {
    static void main() {
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + "  ");
        }
        System.out.println();
        int sum = 0;
        for (int i = 2; i <= 100; i += 2) {
            sum = sum + i;
        }
        System.out.print(sum);
        System.out.println();
        for (int j = 10; j >= 1; j--){
            System.out.print(j + "  ");
        }
        System.out.println();
        int var = 1;
        for (int i = 1; i<=5; i++){
            var = var * i;
        }
        System.out.println(var);

        Scanner sc = new Scanner(System.in);
        System.out.print("请输入一个数字：");
        int a = sc.nextInt();
        int sum2 = 0;
        for (int i = 1; i<=a; i++){
            sum2 = sum2 + i;
        }
        System.out.println(sum2);
        System.out.println();

        for (int i = 1; i<=100; i++){
            if(i % 3 == 0 && i % 5 == 0 ){
                System.out.println(i);
                break;
            }
        }
        for (int i = 1; i<=5; i++) {
            for(int j = 1; j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        int num = 0;
        int c = 1;
        while(c <=100){
            num = num + c;
            c += 1;
        }
        System.out.println(num);

        int d = 0;
        for(int i = 1; i <= 100; i++) {
            if(i % 3 == 0) {
                d += 1;
            }
        }
        System.out.println(d);
        System.out.println();


    }
}
