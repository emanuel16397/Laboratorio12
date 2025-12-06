package com.lab12;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OnlineCourseTest {

    @Test
    void testPlatformAssignment() {
        OnlineCourse oc = new OnlineCourse("Java Web", 50, "Ana", "Udemy");

        assertEquals("Udemy", oc.getPlatform());
    }

    @Test
    void testShowInformation() {
        OnlineCourse oc = new OnlineCourse("Python AI", 40, "Carlos", "Coursera");

        String expected = "[Online] Python AI (40 hs) - Professor: Carlos - Platform: Coursera";

        assertEquals(expected, oc.showInformation());
    }
}
