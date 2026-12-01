public class StudentDemo {
     static void main(){
         Student s1 = new Student();
         s1.name = "张三";
         s1.age = 18;
         s1.score = 88.5;
         s1.show();

        Student s2 = new Student();
        s2.name = "李四";
        s2.age = 18;
        s2.score = 88.5;
        s2.show();
        s1.age = 20;
        s1.show();
        s2.show();
    }

}
