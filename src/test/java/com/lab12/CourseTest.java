package com.lab12;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testConstructorWithProfessor() {
        Course c = new Course("Java", 40, "Alice");

        assertEquals("Java", c.getTitle());
        assertEquals(40, c.getDuration());
        assertEquals("Alice", c.getProfessor());
    }

    @Test
    void testConstructorWithoutProfessor() {
        Course c = new Course("Python", 30);

        assertEquals("Python", c.getTitle());
        assertEquals(30, c.getDuration());
        assertEquals("Unassigned", c.getProfessor());
    }

    @Test
    void testShowInformation() {
        Course c = new Course("Java", 20, "Bob");

        String expected = "[Course] Java (20 hs) - Professor: Bob";

        assertEquals(expected, c.showInformation());
    }
}
