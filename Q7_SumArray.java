public class Q7_SumArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        System.out.println("第7題：陣列總和");
        System.out.println("原始陣列: {10, 20, 30, 40}");
        System.out.println("總和: " + sum(arr));
    }

    public static int sum(int[] arr) {
        int total = 0;

        for (int value : arr) {
            total += value;
        }

        return total;
    }
}
