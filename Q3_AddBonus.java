import java.util.Arrays;

public class Q3_AddBonus {
    public static void main(String[] args) {
        int[] scores = {70, 80, 90};
        System.out.println("第3題：每個分數加 5 分");
        System.out.println("原始分數: " + Arrays.toString(scores));
        addBonus(scores);
        System.out.println("加 bonus 後: " + Arrays.toString(scores));
    }

    public static void addBonus(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            scores[i] += 5;
        }
    }
}
