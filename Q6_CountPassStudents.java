public class Q6_CountPassStudents {
    public static void main(String[] args) {
        int[] scores = {55, 60, 72, 48, 90};
        int count = 0;

        System.out.println("第6題：計算及格人數");
        System.out.println("原始分數: {55, 60, 72, 48, 90}");

        for (int score : scores) {
            if (score >= 60) {
                count++;
            }
        }

        System.out.println("及格人數: " + count);
    }
}
