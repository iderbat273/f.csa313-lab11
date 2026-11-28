package mn.edu.must.sqat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScholarshipBoundaryTest {

    private final ScholarshipCalculator calc =
            new ScholarshipCalculator();

    @Test
    void letterGrade_exactThresholds() {
        assertEquals("A", calc.letterGrade(90));
        assertEquals("B", calc.letterGrade(89.99));

        assertEquals("B", calc.letterGrade(80));
        assertEquals("C", calc.letterGrade(79.99));

        assertEquals("C", calc.letterGrade(70));
        assertEquals("D", calc.letterGrade(69.99));

        assertEquals("D", calc.letterGrade(60));
        assertEquals("F", calc.letterGrade(59.99));
    }

    @Test
    void letterGrade_validInputLimits() {
        assertEquals("F", calc.letterGrade(0));
        assertEquals("A", calc.letterGrade(100));
    }

    @Test
    void letterGrade_invalidInputLimits() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(-0.01));

        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(100.01));
    }

    @Test
    void gpa_eachLetterGradeIndependently() {
        assertEquals(4.0, calc.gpa(new double[]{95}), 1e-9);
        assertEquals(3.0, calc.gpa(new double[]{85}), 1e-9);
        assertEquals(2.0, calc.gpa(new double[]{75}), 1e-9);
        assertEquals(1.0, calc.gpa(new double[]{65}), 1e-9);
        assertEquals(0.0, calc.gpa(new double[]{30}), 1e-9);
    }

    @Test
    void gpa_allGradesMixed() {
        assertEquals(2.0,
                calc.gpa(new double[]{90, 80, 70, 60, 0}),
                1e-9);
    }

    @Test
    void scholarship_gpa38AndCredits15_returns100() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
    }

    @Test
    void scholarship_100PercentIndependentBoundaries() {
        assertEquals(70, calc.scholarship(3.79, 15, false));
        assertEquals(70, calc.scholarship(3.9, 14, false));
        assertEquals(100, calc.scholarship(3.9, 15, false));
    }

    @Test
    void scholarship_70PercentIndependentBoundaries() {
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.39, 12, false));
        assertEquals(50, calc.scholarship(3.5, 11, false));
        assertEquals(70, calc.scholarship(3.5, 12, false));
    }

    @Test
    void scholarship_50PercentBoundary() {
        assertEquals(50, calc.scholarship(3.0, 10, false));
        assertEquals(0, calc.scholarship(2.99, 10, false));
    }

    @Test
    void scholarship_validInputLimits() {
        assertEquals(0, calc.scholarship(0.0, 12, false));
        assertEquals(100, calc.scholarship(4.0, 15, false));
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(0, calc.scholarship(0.0, 0, false));
    }

    @Test
    void scholarship_invalidInputLimits() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(-0.01, 12, false));

        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(4.01, 12, false));

        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(3.5, -1, false));
    }

    @Test
    void scholarship_violationOverridesEligibility() {
        assertEquals(0, calc.scholarship(4.0, 20, true));
        assertEquals(100, calc.scholarship(4.0, 20, false));
    }
}
