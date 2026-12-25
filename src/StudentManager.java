import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
    static void main() {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1 添加学生");
            System.out.println("2 显示全部");
            System.out.println("0 退出");
            System.out.print("请输入代码：");
            int choice = sc.nextInt();

            if (choice == 1){
                System.out.print("请输入学生的姓名：");
                String name = sc.next();
                System.out.print("请输入学生的年龄：");
                int age = sc.nextInt();
                System.out.print("请输入学生的成绩：");
                double score = sc.nextDouble();
                Student s = new Student(name,age,score);
                list.add(s);
            }else if(choice == 2){
                if(list.size() == 0){
                    System.out.println("暂无成绩单");
                }else {
                    for (int i = 0; i < list.size(); i++) {
                        System.out.println(list.get(i));
                    }
                }
            }else if(choice == 0){
                break;
            }else {
                System.out.println("您输入的代码有误");
            }
            System.out.println();
        }
    }
}
