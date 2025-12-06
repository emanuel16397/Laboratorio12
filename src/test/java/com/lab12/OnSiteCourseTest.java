package com.lab12;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OnSiteCourseTest {

    @Test
    void testRoomAndQuotaAssignment() {
        OnSiteCourse osc = new OnSiteCourse("C++", 60, "Laura", "Aula 1", 25);

        assertEquals("Aula 1", osc.getRoom());
        assertEquals(25, osc.getMaxQuota());
    }

    @Test
    void testShowInformation() {
        OnSiteCourse osc = new OnSiteCourse("SQL", 30, "Marcos", "Lab 3", 15);

        String expected = "[On Site] SQL (30 hs) - Professor: Marcos - Room: Lab 3, Quota: 15";

        assertEquals(expected, osc.showInformation());
    }
}
