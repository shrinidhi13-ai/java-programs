public class numbers {
    public static void main(String[] args) {
        int[] arr = {10, 60, 30, 80, 45, 100, 55};
        int count = countGreaterThan50(arr);
        System.out.println("Numbers greater than 50: " + count);
    }

    public static int countGreaterThan50(int[] arr) {
        int count = 0;
        for (int num : arr) {
            if (num > 50) {
                count++;
            }
        }
        return count;
    }
}