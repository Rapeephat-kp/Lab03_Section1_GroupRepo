package lab3;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class FizzBuzzTest {

    @Test
    public void testNumberOne() {
        assertEquals("1", FizzBuzz.convert(1));
    }
    
}