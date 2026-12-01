public class ScoreLevel {
    static void main(){
    String s1 = Leverl(22);
        System.out.println(s1);
    }
    static String Leverl(double score){
        if(score>100){
            return "您输入的成绩不合理，值应当在0~100之间";
        }else if (score>=90){
            return "成绩：" + score + "等级:优" ;
        }else if (score>=80){
            return "成绩：" + score + "等级:良" ;
        }else if (score>=60){
            return "成绩：" + score + "等级:及格" ;
        }else if (score<0){
           return "您输入的成绩不合理，值应当在0~100之间";
        }else{
            return "成绩：" + score + "等级:不及格" ;
        }
    }
}
