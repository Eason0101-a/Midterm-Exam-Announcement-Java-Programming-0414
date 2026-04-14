public class Q1_AverageScore {
    public static void main(String[] args) {
        int[] scores = {70, 80, 90};
        int sum = 0;

        System.out.println("第1題：計算平均分數");
        System.out.println("分數: {70, 80, 90}");
        for (int score : scores) {
            sum += score;
        }

        double average = (double) sum / scores.length;
        System.out.println("平均分數: " + average);
    }
}
