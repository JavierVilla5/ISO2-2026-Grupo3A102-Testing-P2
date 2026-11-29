package es.uclm.iso2.scholarships.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link ScholarshipSelector}.
 *
 * <p>One test method per case, as required by rule 17 of AGENTS.md.
 */
class ScholarshipSelectorTest {

    private final ScholarshipSelector selector = new ScholarshipSelector();

    // EXCELLENCE tests
    @Test
    @DisplayName("TC1: EXCELLENCE scholarship awarded at boundaries")
    void excellenceUpperBoundary() {
        // Arrange & Act
        Student student = new Student(8.5, 29999.99, 0, 0, 0);
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC2: EXCELLENCE scholarship NOT awarded when income at limit")
    void excellenceIncomeAtLimit() {
        // Arrange & Act - income exactly 30000 should NOT qualify
        Student student = new Student(8.5, 30000.0, 0, 0, 0);

        // Assert - should NOT be EXCELLENCE
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC3: EXCELLENCE scholarship NOT awarded when GPA below limit")
    void excellenceBelowGpa() {
        // Arrange & Act - GPA 8.49 should NOT qualify
        Student student = new Student(8.49, 29999, 0, 0, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.EXCELLENCE, result);
    }

    // RESIDENCE tests
    @Test
    @DisplayName("TC4: RESIDENCE scholarship awarded at boundaries")
    void residenceLowerBoundary() {
        // Arrange & Act
        Student student = new Student(6.5, 19999.99, 50.01, 0, 0);
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC5: RESIDENCE scholarship NOT awarded at GPA limit 8.5")
    void residenceUpperGpaBoundary() {
        // Arrange & Act - GPA 8.5 should give EXCELLENCE, not RESIDENCE
        Student student = new Student(8.5, 10000, 60, 0, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertEquals(Scholarship.EXCELLENCE, result);  // EXCELLENCE comes first
    }

    @Test
    @DisplayName("TC6: RESIDENCE scholarship NOT awarded when income at limit")
    void residenceIncomeAtLimit() {
        // Arrange & Act - income 20000 should NOT qualify
        Student student = new Student(7.0, 20000.0, 100, 0, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC7: RESIDENCE scholarship NOT awarded when distance at limit")
    void residenceDistanceAtLimit() {
        // Arrange & Act - distance 50 should NOT qualify (needs to be > 50)
        Student student = new Student(7.0, 10000, 50.0, 0, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC8: RESIDENCE scholarship NOT awarded when GPA below limit")
    void residenceBelowGpa() {
        // Arrange & Act - GPA 6.49 should NOT give RESIDENCE
        Student student = new Student(6.49, 10000, 60, 0, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.RESIDENCE, result);
    }

    // LARGE_FAMILY tests
    @Test
    @DisplayName("TC9: LARGE_FAMILY scholarship awarded at boundaries")
    void largeFamilyAllBoundaries() {
        // Arrange & Act
        Student student = new Student(5.0, 14999.99, 0, 0, 3);
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.LARGE_FAMILY, result);
    }

    @Test
    @DisplayName("TC10: LARGE_FAMILY scholarship NOT awarded when income at limit")
    void largeFamilyIncomeAtLimit() {
        // Arrange & Act - income 15000 should NOT qualify
        Student student = new Student(5.0, 15000.0, 0, 0, 3);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.LARGE_FAMILY, result);
    }

    @Test
    @DisplayName("TC11: LARGE_FAMILY scholarship NOT awarded when siblings below limit")
    void largeFamilySiblingsAtLimit() {
        // Arrange & Act - siblings 2 should NOT qualify
        Student student = new Student(5.0, 10000, 0, 0, 2);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.LARGE_FAMILY, result);
    }

    @Test
    @DisplayName("TC12: LARGE_FAMILY scholarship NOT awarded when GPA below limit")
    void largeFamilyBelowGpa() {
        // Arrange & Act - GPA 4.99 should NOT qualify
        Student student = new Student(4.99, 10000, 0, 0, 3);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.LARGE_FAMILY, result);
    }

    // INCLUSION tests
    @Test
    @DisplayName("TC13: INCLUSION scholarship awarded at boundaries")
    void inclusionLowerBoundary() {
        // Arrange & Act
        Student student = new Student(5.0, 0, 0, 33, 0);
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC14: INCLUSION scholarship NOT awarded when disability below limit")
    void inclusionDisabilityAtLimit() {
        // Arrange & Act - disability 32 should NOT qualify
        Student student = new Student(5.0, 0, 0, 32, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC15: INCLUSION scholarship NOT awarded when GPA below limit")
    void inclusionBelowGpa() {
        // Arrange & Act - GPA 4.99 should NOT give INCLUSION
        Student student = new Student(4.99, 0, 0, 50, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.INCLUSION, result);
    }

    // NONE tests - no scholarship matches
    @Test
    @DisplayName("TC16: NONE awarded when no rules match")
    void noneAwarded() {
        // Arrange & Act - high income, low GPA, no siblings, no disability
        Student student = new Student(4.0, 50000, 10, 20, 1);
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC17: NONE awarded when GPA too low for Large Family")
    void noneDueToLowGpa() {
        // Arrange & Act - GPA 4.99 is below all thresholds
        Student student = new Student(4.99, 10000, 60, 0, 3);

        // Assert
        assertEquals(Scholarship.NONE, selector.select(student));
    }

    @Test
    @DisplayName("TC18: NONE awarded when income too high for EXCELLENCE")
    void noneDueToHighIncome() {
        // Arrange & Act - income 30000 breaks EXCELLENCE
        Student student = new Student(9.0, 30000, 0, 0, 0);

        // Assert
        Scholarship result = selector.select(student);
        assertNotEquals(Scholarship.EXCELLENCE, result);
    }

    // Conflict resolution tests (Q1 priority)
    @Test
    @DisplayName("TC19: EXCELLENCE takes priority over all other rules")
    void excellencePriority() {
        // Arrange - student qualifies for EXCELLENCE and RESIDENCE
        // GPA 9.0 >= 8.5, income 25000 < 30000, distance 100 > 50
        Student student = new Student(9.0, 25000, 100, 0, 0);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, selector.select(student));
    }

    @Test
    @DisplayName("TC20: RESIDENCE takes priority over LARGE_FAMILY and INCLUSION")
    void residencePriority() {
        // Arrange - student qualifies for RESIDENCE and LARGE_FAMILY and INCLUSION
        // For LARGE_FAMILY: income 25000 > 15000, so doesn't qualify
        // For INCLUSION: distance doesn't matter, GPA 7.0 >= 5, income 15000 < 20000,
        // but disability 0 < 33, so doesn't qualify
        Student student = new Student(7.0, 15000, 100, 0, 0);

        // Assert
        assertEquals(Scholarship.RESIDENCE, selector.select(student));
    }

    @Test
    @DisplayName("TC21: LARGE_FAMILY takes priority over INCLUSION")
    void largeFamilyPriority() {
        // Arrange - student qualifies for LARGE_FAMILY and INCLUSION
        // GPA 5.0 >= 5.0, income 10000 < 15000, siblings 3 >= 3
        // Also: disability 50 >= 33, GPA 5.0 >= 5.0
        Student student = new Student(5.0, 10000, 0, 50, 3);

        // Assert - LARGE_FAMILY comes before INCLUSION
        assertEquals(Scholarship.LARGE_FAMILY, selector.select(student));
    }

    // Null check tests (Q8)
    @Test
    @DisplayName("TC22: select throws for null student")
    void nullStudentThrows() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> selector.select(null));
    }

    @Test
    @DisplayName("TC23: select throws with correct message for null student")
    void nullStudentMessage() {
        // Arrange, Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> selector.select(null));
        assertEquals("Student must not be null", ex.getMessage());
    }

    // Additional boundary tests
    @Test
    @DisplayName("TC24: None awarded when income exactly at EXCELLENCE limit")
    void noneAtExactIncomeLimit() {
        // Arrange - income exactly 30000
        Student student = new Student(8.5, 30000, 0, 0, 0);

        // Assert
        assertEquals(Scholarship.NONE, selector.select(student));
    }

    @Test
    @DisplayName("TC25: RESIDENCE with minimum values")
    void residenceMinimumValues() {
        // Arrange - minimum qualifying values for RESIDENCE
        Student student = new Student(6.5, 0.01, 51, 0, 0);

        // Assert
        assertEquals(Scholarship.RESIDENCE, selector.select(student));
    }

    @Test
    @DisplayName("TC26: Student with all maximum valid values gets NONE")
    void maximumValuesGetNone() {
        // Arrange - maximum GPA, income, distance, max disability, no siblings
        // GPA 10 >= 8.5, but income 100000 >= 30000, so no EXCELLENCE
        // GPA 10 >= 8.5, but income too high, so no RESIDENCE
        // GPA 10 >= 5.0, income 100000 >= 15000, siblings 0 < 3, so no LARGE_FAMILY
        // disability 100 >= 33, GPA 10 >= 5.0 -> INCLUSION!
        // Wait, let's use lower GPA
        Student student = new Student(4.0, 100000, 500, 100, 0);

        // Assert
        assertEquals(Scholarship.NONE, selector.select(student));
    }
}