import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
    static void main() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        while(true){
            System.out.println("1 添加学生");
            System.out.println("2 显示全部");
            System.out.println("3 成绩查找");
            System.out.println("4 修改成绩");
            System.out.println("5 删除");
            System.out.println("0 退出");
            System.out.print("请输入代码：");
            int choice = sc.nextInt();
            if (choice == 1){
                System.out.print("请输入学生姓名：");
                String name = sc.next();
                System.out.print("请输入学生年龄：");
                int age = sc.nextInt();
                System.out.print("请输入学生成绩：");
                double score = sc.nextDouble();
                Student s = new Student(name,age,score);
                list.add(s);
                System.out.println();
            } else if (choice == 2) {
                for (int i = 0; i < list.size(); i++) {
                    System.out.println(list.get(i));
                }
                if (list.size() == 0) {
                    System.out.println("暂无学生成绩单");
                }
                System.out.println();
            }else if (choice == 3) {
                System.out.print("请输入需要查找的对象：");
                String name = sc.next();
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (name.equals(list.get(i).getName())) {
                        System.out.println(list.get(i));
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("暂无该学生信息");
                }
                System.out.println();
            }else if (choice == 4) {
                System.out.print("请输入需要修改的对象：");
                String name = sc.next();
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (name.equals(list.get(i).getName())) {
                        System.out.print("请输入新成绩：");
                        double score = sc.nextDouble();
                        list.get(i).setScore(score);
                        System.out.println("修改成功");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("暂无该学生信息");
                }
                System.out.println();
            }else if (choice == 5) {
                System.out.print("请输入需要删除的对象：");
                String name = sc.next();
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (name.equals(list.get(i).getName())) {
                        list.remove(i);
                        System.out.println("删除成功");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("暂无该学生信息");
                }
                System.out.println();
            }else if (choice == 0) {
                break;
            }else {
                System.out.println("代码输入有误，请在0~5之间选择并输入");
            }
        }
    }
}
