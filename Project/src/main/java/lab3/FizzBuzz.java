package lab3;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz 
{
    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;

    public static String convert(int n) {
            if (isDivisible(n, FIZZ_DIVISOR) && isDivisible(n, 5)) return "FizzBuzz";
            if (isDivisible(n, FIZZ_DIVISOR)) return "Fizz";
            if (isDivisible(n, BUZZ_DIVISOR)) return "Buzz";
        return String.valueOf(n);
    }

    private static boolean isDivisible(int n, int division){
        return n % division == 0;
    }

     public static List<String> generate() {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            result.add(convert(i));
        }
        return result;
    }

    public static void main(String[] args) {
        for (String s : generate()) {
            System.out.println(s);
        }
    }

}
