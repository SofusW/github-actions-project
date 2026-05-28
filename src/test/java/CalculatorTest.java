import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {


    @Test
    void testAdd() {

        Calculator calc = new Calculator();
        assertEquals(4, calc.add(2, 2));

    }
    
    @Test
    void testSubtract() {
        
        Calculator calc = new Calculator();
        assertEquals(2, calc.subtract(6, 4));
        
    }
    
    @Test
    void testMultiply() {
        
        Calculator calc = new Calculator();
        assertEquals(12, calc.multiply(3, 4));
        
    }



}

