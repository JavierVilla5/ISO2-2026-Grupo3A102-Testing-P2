package es.uclm.iso2.scholarships.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * JUnit tests of the constructor of {@link Student}: cases TC-001 to TC-017 of the test design of Step 2
 * ({@code TW.02.01-test-design.md}, sections 5 to 8).
 *
 * <p>One method per case (rule 17 of AGENTS.md). The valid values check the five getters, and each invalid value must
 * throw the {@link IllegalArgumentException} that names the field (Q5 of the README).
 */
class StudentTest {

    /** Tolerance used to compare the {@code double} data, which are stored as they are received. */
    private static final double DELTA = 0.001;

    @Test
    @DisplayName("TC-001: GPA 0, income 0, distance 0, disability 0 and 0 siblings are valid and the getters return them")
    void tc001() {
        // Arrange & Act
        Student student = new Student(0.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(0.0, student.getGpa(), DELTA);
        assertEquals(0.0, student.getFamilyIncome(), DELTA);
        assertEquals(0.0, student.getDistance(), DELTA);
        assertEquals(0, student.getDisabilityDegree());
        assertEquals(0, student.getSiblings());
    }

    @Test
    @DisplayName("TC-002: GPA 10, income 0, distance 0, disability 100 and 0 siblings are valid and the getters return them")
    void tc002() {
        // Arrange & Act
        Student student = new Student(10.0, 0.0, 0.0, 100, 0);

        // Assert
        assertEquals(10.0, student.getGpa(), DELTA);
        assertEquals(0.0, student.getFamilyIncome(), DELTA);
        assertEquals(0.0, student.getDistance(), DELTA);
        assertEquals(100, student.getDisabilityDegree());
        assertEquals(0, student.getSiblings());
    }

    @Test
    @DisplayName("TC-016: GPA 0, income 0, distance 0, disability 100 and 0 siblings are valid and the getters return them")
    void tc016() {
        // Arrange & Act
        Student student = new Student(0.0, 0.0, 0.0, 100, 0);

        // Assert
        assertEquals(0.0, student.getGpa(), DELTA);
        assertEquals(0.0, student.getFamilyIncome(), DELTA);
        assertEquals(0.0, student.getDistance(), DELTA);
        assertEquals(100, student.getDisabilityDegree());
        assertEquals(0, student.getSiblings());
    }

    @Test
    @DisplayName("TC-017: GPA 10, income 0, distance 0, disability 0 and 0 siblings are valid and the getters return them")
    void tc017() {
        // Arrange & Act
        Student student = new Student(10.0, 0.0, 0.0, 0, 0);

        // Assert
        assertEquals(10.0, student.getGpa(), DELTA);
        assertEquals(0.0, student.getFamilyIncome(), DELTA);
        assertEquals(0.0, student.getDistance(), DELTA);
        assertEquals(0, student.getDisabilityDegree());
        assertEquals(0, student.getSiblings());
    }

    @Test
    @DisplayName("TC-003: GPA -0.1 throws IllegalArgumentException")
    void tc003() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(-0.1, 1000.0, 10.0, 0, 1));

        // Assert
        assertEquals("GPA must be between 0 and 10", exception.getMessage());
    }

    @Test
    @DisplayName("TC-004: GPA 10.1 throws IllegalArgumentException")
    void tc004() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(10.1, 1000.0, 10.0, 0, 1));

        // Assert
        assertEquals("GPA must be between 0 and 10", exception.getMessage());
    }

    @Test
    @DisplayName("TC-005: GPA NaN throws IllegalArgumentException")
    void tc005() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(Double.NaN, 1000.0, 10.0, 0, 1));

        // Assert
        assertEquals("GPA must be between 0 and 10", exception.getMessage());
    }

    @Test
    @DisplayName("TC-006: GPA +Inf throws IllegalArgumentException")
    void tc006() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(Double.POSITIVE_INFINITY, 1000.0, 10.0, 0, 1));

        // Assert
        assertEquals("GPA must be between 0 and 10", exception.getMessage());
    }

    @Test
    @DisplayName("TC-007: income -0.01 throws IllegalArgumentException")
    void tc007() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, -0.01, 10.0, 0, 1));

        // Assert
        assertEquals("Family income must be 0 or more", exception.getMessage());
    }

    @Test
    @DisplayName("TC-008: income NaN throws IllegalArgumentException")
    void tc008() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, Double.NaN, 10.0, 0, 1));

        // Assert
        assertEquals("Family income must be 0 or more", exception.getMessage());
    }

    @Test
    @DisplayName("TC-009: income -Inf throws IllegalArgumentException")
    void tc009() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, Double.NEGATIVE_INFINITY, 10.0, 0, 1));

        // Assert
        assertEquals("Family income must be 0 or more", exception.getMessage());
    }

    @Test
    @DisplayName("TC-010: distance -0.1 throws IllegalArgumentException")
    void tc010() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, 1000.0, -0.1, 0, 1));

        // Assert
        assertEquals("Distance must be 0 or more", exception.getMessage());
    }

    @Test
    @DisplayName("TC-011: distance NaN throws IllegalArgumentException")
    void tc011() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, 1000.0, Double.NaN, 0, 1));

        // Assert
        assertEquals("Distance must be 0 or more", exception.getMessage());
    }

    @Test
    @DisplayName("TC-012: distance +Inf throws IllegalArgumentException")
    void tc012() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, 1000.0, Double.POSITIVE_INFINITY, 0, 1));

        // Assert
        assertEquals("Distance must be 0 or more", exception.getMessage());
    }

    @Test
    @DisplayName("TC-013: disability -1 throws IllegalArgumentException")
    void tc013() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, 1000.0, 10.0, -1, 1));

        // Assert
        assertEquals("Disability degree must be between 0 and 100", exception.getMessage());
    }

    @Test
    @DisplayName("TC-014: disability 101 throws IllegalArgumentException")
    void tc014() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, 1000.0, 10.0, 101, 1));

        // Assert
        assertEquals("Disability degree must be between 0 and 100", exception.getMessage());
    }

    @Test
    @DisplayName("TC-015: siblings -1 throws IllegalArgumentException")
    void tc015() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Student(7.0, 1000.0, 10.0, 0, -1));

        // Assert
        assertEquals("Number of siblings must be 0 or more", exception.getMessage());
    }
}
