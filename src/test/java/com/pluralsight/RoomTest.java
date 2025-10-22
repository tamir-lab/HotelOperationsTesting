package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {
    @Test
    public void checkIn_isNotAvailable_True() {
        // Arrange
        Room testRoom = new Room(2, 139.00);
        // Act
        testRoom.checkIn();
        // Assert
        assertFalse(testRoom.isAvailable());
    }

    @Test
    public void checkIn_isOccupied_False() {
        // Arrange
        Room testRoom = new Room(2, 139.00);
        // Act
        testRoom.checkout();
        // Assert
        assertFalse(testRoom.isOccupied());
    }

    @Test
    public void checkOut_isOccupied_False() {
        // Arrange
        Room testRoom = new Room(2, 139.00);
        // Act
        testRoom.checkout();
        // Assert
        assertTrue(testRoom.isOccupied());
    }

    @Test
    public void cleanRoom_isOccupied_False() {
        // Arrange
        Room testRoom = new Room(2,139.00);
        testRoom.checkIn();
        // Act
        testRoom.cleanRoom();
        // Assert
        assertTrue(testRoom.isOccupied());
        assertTrue(testRoom.isDirty());
    }

    @Test
    public void cleanRoom_isDirty_False() {
        // Arrange
        Room testRoom = new Room(2,139.00);
        testRoom.checkIn();
        // Act
        testRoom.cleanRoom();
        // Assert
    }
}