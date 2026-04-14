public class Q10_FindMin {
    public static void main(String[] args) {
        int[] arr = {70, 80, 90, 60, 50};
        int min = arr[0];

        System.out.println("第10題：找出最低分");
        System.out.println("原始分數: {70, 80, 90, 60, 50}");

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("最低分: " + min);
    }
}
