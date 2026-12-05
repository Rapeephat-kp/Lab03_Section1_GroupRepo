package lab3;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class FizzBuzzTest {

    @Test
    public void testNumberOne() {
        assertEquals("1", FizzBuzz.convert(1));
    }
    
    @Test
    public void testFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    public void testBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    public void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    public void testNumberTwo() {
        assertEquals("2", FizzBuzz.convert(2));
    }

    @Test
    public void testFizzSix() {
        assertEquals("Fizz", FizzBuzz.convert(6));
    }

    @Test
    public void testBuzzTen() {
        assertEquals("Buzz", FizzBuzz.convert(10));
    }

    @Test
    public void testFizzBuzzThirty() {
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
    }

    // Additional test cases (50-100)

    @Test
    public void testFizzFiftyOne() {
        assertEquals("Fizz", FizzBuzz.convert(51));
    }

    @Test
    public void testBuzzFiftyFive() {
        assertEquals("Buzz", FizzBuzz.convert(55));
    }

    @Test
    public void testFizzBuzzSeventyFive() {
        assertEquals("FizzBuzz", FizzBuzz.convert(75));
    }

    @Test
    public void testBuzzOneHundred() {
        assertEquals("Buzz", FizzBuzz.convert(100));
    }
    
}