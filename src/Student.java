public class Student {
    private String name;
    private int age;
    private double score;

    public Student(String name,int age,double score){
        this.age = age;
        this.name = name;
        this.score = score;
    }

    void show(){
        System.out.println("姓名: "+name+" 年龄: "+age+" 成绩: "+score);
    }
}
