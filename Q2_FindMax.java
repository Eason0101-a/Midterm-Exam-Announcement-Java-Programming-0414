public class Q2_FindMax {
    public static void main(String[] args) {
        int[] arr = {70, 80, 90};
        System.out.println("第2題：找出陣列最大值");
        System.out.println("陣列：{70, 80, 90}");
        System.out.println("最大值: " + findMax(arr));
    }

    public static int findMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
}
