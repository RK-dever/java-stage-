public class LoopDemo {
    static void main(){
        Loop();
        System.out.println();
        int sum =sumTo(50);
        System.out.println(sum);
    }
    static int sumTo(int a){
        int sum = 0;
        for(int i=1;i<=a;i++){
            sum = sum + i;
        }
        return sum;
    }
    static void Loop(){
        for(int i = 1;i<=9;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(j+"*"+i+"="+(j*i)+"  ");
            }
            System.out.println();
        }
    }

}
