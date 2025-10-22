package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {
    @Test
    public void punchInDoubleTime_isEqual8_True() {
        // Arrange
        Employee roger = new Employee(43,"Roger", "SWE", 354.39);
        double time = 8.00;
        double expectedStartTime = 8;
        // Act
        roger.punchIn(time);
        double actualStartTime = roger.getStartTime();
        // Assert
        assertEquals(expectedStartTime,actualStartTime);
    }

    @Test
    public void punchOut_isOccupied_False() {
        // Arrange
        Employee roger = new Employee(435, "Roger", "SWE", 349);
        double endTIme = 17.5;
        roger.punchIn(9.0);
        double expectedHoursWorked = 8.5;
        // Act
        roger.punchOut(endTIme);

        // Assert
        double actualHoursWorked = roger.getHoursWorked();
        assertEquals(expectedHoursWorked, actualHoursWorked);
    }

}