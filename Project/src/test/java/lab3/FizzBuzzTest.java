package lab3;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class FizzBuzzTest {

    @Test
    public void testNumberOne() {
        assertEquals("1", FizzBuzz.convert(1));
    }
    
    @Test
    void testFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void testBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }
    
}