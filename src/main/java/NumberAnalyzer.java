public class NumberAnalyzer {

    public static int countPositive(int first, int second) {

        int[] numbers = {first, second};
        int count = 0;

        for (int i = 0; i < 2; i++) {

            if (numbers[i] > 0) {
                count++;
            }

        }

        return count;
    }

    public static void main(String[] args) {

        int result = countPositive(5, -3);

        System.out.println("So luong so duong: " + result);
    }
}