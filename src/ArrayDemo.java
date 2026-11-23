public class ArrayDemo {
    static void main(String[] args){
        double[] scores = {91, 78, 60,24,95};
        double max = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i]>max){
                max = scores[i];
            }
        }
        System.out.println("最大值为：" + max);
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        double average = sum/scores.length;
        System.out.println("平均值为：" + average);
    }
}
