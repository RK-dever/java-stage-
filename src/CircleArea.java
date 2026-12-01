public class CircleArea {
     static void main(){
         double area = GetArea(12);
         System.out.println(area);

    }
    static double GetArea(double r){
        final double PI = 3.14159;
        return r * r * PI;

    }
}
