package test;

import com.mycompany.accumulator.Accumulator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccumulatorTest {
    @Test
    void provideAValueDivisibleByTheLimit() {
        // Arrange
        Accumulator accumulator = new Accumulator();
        int result = accumulator.add(20);
        // Act
        result = accumulator.add(10);
        // Assert
        Assertions.assertEquals(0, result);
    }
    
    @Test
    void provideAValueGreaterThanLimit() {
        // Arrange
        Accumulator accumulator = new Accumulator();
        int result = accumulator.add(27);
        // Act
        result = accumulator.add(15);
        // Assert
        Assertions.assertEquals(2, result);
    }
    
    @Test
    void provideAValueLessThanLimit() {
        // Arrange
        Accumulator accumulator = new Accumulator();
        // Act
        int result = accumulator.add(2);
        // Assert
        Assertions.assertEquals(2, result);
    }
}
