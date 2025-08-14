package test;

import com.mycompany.stopwatch.StopWatch;
import org.junit.jupiter.api.*;

public class StopWatchTest {
    @Test
    void minutesShouldBeAddedToTheStopWatchIfTheMinutesArePositive() {
        // Arrange
        StopWatch stopWatch = new StopWatch(8);
        // Act
        stopWatch.record(14);
        int minutes = stopWatch.getMinutes();
        // Assert
        Assertions.assertEquals(14, minutes);
    }

    @Test
    void minutesShouldBeIgnoredIfTheyAreNegative() {
        // Arrange
        StopWatch stopWatch = new StopWatch(8);
        // Act
        stopWatch.record(6);
        stopWatch.record(-6);
        int minutes = stopWatch.getMinutes();
        // Assert
        Assertions.assertEquals(6, minutes);
    }
    
    @Test
    void theHoursShouldBeIncreasedIfTheMinutesReach60() {
        // Arrange
        StopWatch stopWatch = new StopWatch(8);
        // Act
        stopWatch.record(200);
        int minutes = stopWatch.getMinutes();
        int hours = stopWatch.getHours();
        // Assert
        Assertions.assertEquals(20, minutes);
        Assertions.assertEquals(3, hours);
    }
    
    @Test
    void theDaysShouldBeIncreasedIfTheHoursReach24() {
        // Arrange
        StopWatch stopWatch = new StopWatch(30);
        // Act
        stopWatch.record(3420);
        int minutes = stopWatch.getMinutes();
        int hours = stopWatch.getHours();
        int days = stopWatch.getDays();
        // Assert
        Assertions.assertEquals(0, minutes);
        Assertions.assertEquals(3, hours);
        Assertions.assertEquals(2, days);
    }
    
    @Test
    void theDaysShouldBeIncreasedIfTheHoursReachًDailyWorkingHours() {
        // Arrange
        StopWatch stopWatch = new StopWatch(8);
        // Act
        stopWatch.record(3420);
        int minutes = stopWatch.getMinutes();
        int hours = stopWatch.getHours();
        int days = stopWatch.getDays();
        // Assert
        Assertions.assertEquals(0, minutes);
        Assertions.assertEquals(1, hours);
        Assertions.assertEquals(7, days);
    }
}
