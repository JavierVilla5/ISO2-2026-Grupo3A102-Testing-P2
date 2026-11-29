package es.uclm.iso2.scholarships.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link Student}.
 *
 * <p>One test method per case, as required by rule 17 of AGENTS.md.
 */
class StudentTest {

    @Test
    @DisplayName("TC1: Constructor creates student with valid data")
    void validStudentCreation() {
        // Arrange & Act
        Student student = new Student(8.5, 25000.0, 60.0, 0, 1);

        // Assert
        assertEquals(8.5, student.getGpa());
        assertEquals(25000.0, student.getFamilyIncome());
        assertEquals(60.0, student.getDistance());
        assertEquals(0, student.getDisabilityDegree());
        assertEquals(1, student.getSiblings());
    }

    @Test
    @DisplayName("TC2: GPA at lower boundary 0")
    void gpaAtLowerBoundary() {
        // Arrange & Act
        Student student = new Student(0.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("TC3: GPA at upper boundary 10")
    void gpaAtUpperBoundary() {
        // Arrange & Act
        Student student = new Student(10.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(10.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("TC4: GPA invalid below 0")
    void gpaInvalidBelowZero() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(-0.1, 0, 0, 0, 0));
    }

    @Test
    @DisplayName("TC5: GPA invalid above 10")
    void gpaInvalidAboveMax() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(10.1, 0, 0, 0, 0));
    }

    @Test
    @DisplayName("TC6: GPA NaN invalid")
    void gpaNaNInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(Double.NaN, 0, 0, 0, 0));
    }

    @Test
    @DisplayName("TC7: Family income at lower boundary 0")
    void familyIncomeAtLowerBoundary() {
        // Arrange & Act
        Student student = new Student(5.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(0.0, student.getFamilyIncome());
    }

    @Test
    @DisplayName("TC8: Family income negative invalid")
    void familyIncomeNegativeInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, -0.01, 0, 0, 0));
    }

    @Test
    @DisplayName("TC9: Family income NaN invalid")
    void familyIncomeNaNInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, Double.NaN, 0, 0, 0));
    }

    @Test
    @DisplayName("TC10: Distance at lower boundary 0")
    void distanceAtLowerBoundary() {
        // Arrange & Act
        Student student = new Student(5.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(0.0, student.getDistance());
    }

    @Test
    @DisplayName("TC11: Distance negative invalid")
    void distanceNegativeInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, 0, -0.01, 0, 0));
    }

    @Test
    @DisplayName("TC12: Distance NaN invalid")
    void distanceNaNInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, 0, Double.NaN, 0, 0));
    }

    @Test
    @DisplayName("TC13: Disability degree at lower boundary 0")
    void disabilityDegreeAtLowerBoundary() {
        // Arrange & Act
        Student student = new Student(5.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(0, student.getDisabilityDegree());
    }

    @Test
    @DisplayName("TC14: Disability degree at upper boundary 100")
    void disabilityDegreeAtUpperBoundary() {
        // Arrange & Act
        Student student = new Student(5.0, 0.0, 0.0, 100, 0);

        // Assert
        assertEquals(100, student.getDisabilityDegree());
    }

    @Test
    @DisplayName("TC15: Disability degree below 0 invalid")
    void disabilityDegreeBelowZeroInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, 0, 0, -1, 0));
    }

    @Test
    @DisplayName("TC16: Disability degree above 100 invalid")
    void disabilityDegreeAboveMaxInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, 0, 0, 101, 0));
    }

    @Test
    @DisplayName("TC17: Siblings at lower boundary 0")
    void siblingsAtLowerBoundary() {
        // Arrange & Act
        Student student = new Student(5.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(0, student.getSiblings());
    }

    @Test
    @DisplayName("TC18: Siblings negative invalid")
    void siblingsNegativeInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, 0, 0, 0, -1));
    }

    @Test
    @DisplayName("TC19: GPA infinity invalid")
    void gpaInfinityInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(Double.POSITIVE_INFINITY, 0, 0, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Student(Double.NEGATIVE_INFINITY, 0, 0, 0, 0));
    }

    @Test
    @DisplayName("TC20: Family income infinity invalid")
    void familyIncomeInfinityInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, Double.POSITIVE_INFINITY, 0, 0, 0));
    }

    @Test
    @DisplayName("TC21: Distance infinity invalid")
    void distanceInfinityInvalid() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Student(5.0, 0, Double.POSITIVE_INFINITY, 0, 0));
    }

    @Test
    @DisplayName("TC22: GPA validation message correct")
    void gpaValidationMessage() {
        // Arrange, Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Student(-1, 0, 0, 0, 0));
        assertEquals("GPA must be between 0 and 10", ex.getMessage());
    }

    @Test
    @DisplayName("TC23: Family income validation message correct")
    void familyIncomeValidationMessage() {
        // Arrange, Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Student(5, -1, 0, 0, 0));
        assertEquals("Family income must be 0 or more", ex.getMessage());
    }

    @Test
    @DisplayName("TC24: Distance validation message correct")
    void distanceValidationMessage() {
        // Arrange, Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Student(5, 0, -1, 0, 0));
        assertEquals("Distance must be 0 or more", ex.getMessage());
    }

    @Test
    @DisplayName("TC25: Disability degree validation message correct")
    void disabilityDegreeValidationMessage() {
        // Arrange, Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Student(5, 0, 0, -1, 0));
        assertEquals("Disability degree must be between 0 and 100", ex.getMessage());
    }

    @Test
    @DisplayName("TC26: Siblings validation message correct")
    void siblingsValidationMessage() {
        // Arrange, Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Student(5, 0, 0, 0, -1));
        assertEquals("Number of siblings must be 0 or more", ex.getMessage());
    }
}