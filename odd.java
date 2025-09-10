public class odd {
    public static void main(String args[]) {
        int count = 0;
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                count++;
                sum += i;
            }
        }
        System.out.println("Total sum odd number between 1-100 : " + sum);
    }
}