//WAP to create class Number with only one private instance variable as a double primitive type,include the
// following methods isZero(), isPositive(), isNegative( ), isOdd( ), isEven( ), isPrime(),isAmstrong()in this
// class and all above methods should return boolean primitive type like for isPositive() should return “Positive = True”.

class Number {
    private double value;
        public Number(double value) {
            this.value = value;
        }
        public String isZero() {
            return "Zero = " + (value == 0);
        }
        public String isPositive() {
            return "Positive = " + (value > 0);
        }
        public String isNegative() {
            return "Negative = " + (value < 0);
        }
        public String isOdd() {
            if (value % 2 != 0)
                return "Odd = true";
            else
                return "Odd = false";
        }
        public String isEven() {
            if (value % 2 == 0)
                return "Even = true";
            else
                return "Even = false";
        }
        public String isPrime() {
            int n = (int) value;
            if (n <= 1) return "Prime = false";
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return "Prime = false";
            }
            return "Prime = true";
        }       public String isArmstrong() {
            int n = (int) value;
            int original = n, sum = 0, digits = 0;

            int temp = n;
            while (temp > 0) {
                digits++;
                temp /= 10;
            }
            temp = n;
            while (temp > 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, digits);
                temp /= 10;
            }
            return "Armstrong = " + (sum == original);
        }
}
public class ClassNumber{
        public static void main(String[] args) {
            Number num = new Number(163);

            System.out.println(num.isZero());
            System.out.println(num.isPositive());
            System.out.println(num.isNegative());
            System.out.println(num.isOdd());
            System.out.println(num.isEven());
            System.out.println(num.isPrime());
            System.out.println(num.isArmstrong());
        }
}
