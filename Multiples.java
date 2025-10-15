public class Multiples {
    public static void main(String[] args) {
       int num1 = Integer.parseInt(args[0]);
       int num2 = Integer.parseInt(args[1]);

        boolean isFirstZero = (num1 == 0);
        boolean isSecondZero = (num2 == 0);
        boolean isMultiple = (num2 != 0) && (num1 % num2 == 0);

        boolean result = isFirstZero || isSecondZero || isMultiple;

        System.out.println(result);
    }
}