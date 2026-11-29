package es.uclm.iso2.scholarships.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * JUnit tests of {@link ScholarshipSelector#select(Student)}: cases TC-018 to TC-108 of the test design of Step 2
 * ({@code TW.02.01-test-design.md}, sections 5 to 8), which include the pairwise rows, the priority conflicts of Q1
 * and the cases of decision and MC/DC coverage.
 *
 * <p>One method per case (rule 17 of AGENTS.md), in the order of the catalogue.
 */
class ScholarshipSelectorTest {

    /** Selector under test; it has no state, so one instance serves every case. */
    private final ScholarshipSelector selector = new ScholarshipSelector();

    @Test
    @DisplayName("TC-018: GPA 0, income 0, distance 0, disability 0 and 2 siblings return NONE")
    void tc018() {
        // Arrange
        Student student = new Student(0.0, 0.0, 0.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-019: GPA 4.9, income 14999.99, distance 50, disability 32 and 3 siblings return NONE")
    void tc019() {
        // Arrange
        Student student = new Student(4.9, 14999.99, 50.0, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-020: GPA 5.0, income 15000, distance 50.1, disability 33 and 2 siblings return INCLUSION")
    void tc020() {
        // Arrange
        Student student = new Student(5.0, 15000.0, 50.1, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-021: GPA 6.4, income 19999.99, distance 0, disability 0 and 3 siblings return NONE")
    void tc021() {
        // Arrange
        Student student = new Student(6.4, 19999.99, 0.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-022: GPA 6.5, income 20000, distance 50, disability 32 and 2 siblings return NONE")
    void tc022() {
        // Arrange
        Student student = new Student(6.5, 20000.0, 50.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-023: GPA 8.4, income 29999.99, distance 50.1, disability 33 and 3 siblings return INCLUSION")
    void tc023() {
        // Arrange
        Student student = new Student(8.4, 29999.99, 50.1, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-024: GPA 8.45, income 30000, distance 0, disability 0 and 2 siblings return NONE")
    void tc024() {
        // Arrange
        Student student = new Student(8.45, 30000.0, 0.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-025: GPA 8.5, income 0, distance 50, disability 32 and 3 siblings return EXCELLENCE")
    void tc025() {
        // Arrange
        Student student = new Student(8.5, 0.0, 50.0, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-026: GPA 10, income 14999.99, distance 50.1, disability 33 and 2 siblings return EXCELLENCE")
    void tc026() {
        // Arrange
        Student student = new Student(10.0, 14999.99, 50.1, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-027: A null student throws IllegalArgumentException")
    void tc027() {
        // Arrange & Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> selector.select(null));

        // Assert
        assertEquals("Student must not be null", exception.getMessage());
    }

    @Test
    @DisplayName("TC-028: GPA 8.4, income 29999.99, distance 50.1, disability 33 and 2 siblings return INCLUSION")
    void tc028() {
        // Arrange
        Student student = new Student(8.4, 29999.99, 50.1, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-029: GPA 4.9, income 14999.99, distance 50.1, disability 0 and 3 siblings return NONE")
    void tc029() {
        // Arrange
        Student student = new Student(4.9, 14999.99, 50.1, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-030: GPA 5.0, income 15000, distance 50, disability 33 and 3 siblings return INCLUSION")
    void tc030() {
        // Arrange
        Student student = new Student(5.0, 15000.0, 50.0, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-031: GPA 8.45, income 15000, distance 0, disability 32 and 2 siblings return NONE")
    void tc031() {
        // Arrange
        Student student = new Student(8.45, 15000.0, 0.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-032: GPA 6.4, income 0, distance 50, disability 0 and 2 siblings return NONE")
    void tc032() {
        // Arrange
        Student student = new Student(6.4, 0.0, 50.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-033: GPA 10, income 20000, distance 0, disability 0 and 3 siblings return EXCELLENCE")
    void tc033() {
        // Arrange
        Student student = new Student(10.0, 20000.0, 0.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-034: GPA 6.5, income 19999.99, distance 50.1, disability 32 and 3 siblings return RESIDENCE")
    void tc034() {
        // Arrange
        Student student = new Student(6.5, 19999.99, 50.1, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC-035: GPA 4.9, income 30000, distance 50, disability 32 and 2 siblings return NONE")
    void tc035() {
        // Arrange
        Student student = new Student(4.9, 30000.0, 50.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-036: GPA 0, income 14999.99, distance 0, disability 33 and 2 siblings return NONE")
    void tc036() {
        // Arrange
        Student student = new Student(0.0, 14999.99, 0.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-037: GPA 8.5, income 20000, distance 50, disability 33 and 2 siblings return EXCELLENCE")
    void tc037() {
        // Arrange
        Student student = new Student(8.5, 20000.0, 50.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-038: GPA 6.4, income 30000, distance 50.1, disability 33 and 3 siblings return INCLUSION")
    void tc038() {
        // Arrange
        Student student = new Student(6.4, 30000.0, 50.1, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-039: GPA 8.5, income 29999.99, distance 0, disability 0 and 3 siblings return EXCELLENCE")
    void tc039() {
        // Arrange
        Student student = new Student(8.5, 29999.99, 0.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-040: GPA 8.4, income 0, distance 0, disability 32 and 3 siblings return LARGE_FAMILY")
    void tc040() {
        // Arrange
        Student student = new Student(8.4, 0.0, 0.0, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.LARGE_FAMILY, result);
    }

    @Test
    @DisplayName("TC-041: GPA 10, income 19999.99, distance 50, disability 33 and 2 siblings return EXCELLENCE")
    void tc041() {
        // Arrange
        Student student = new Student(10.0, 19999.99, 50.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-042: GPA 6.5, income 30000, distance 0, disability 0 and 2 siblings return NONE")
    void tc042() {
        // Arrange
        Student student = new Student(6.5, 30000.0, 0.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-043: GPA 5.0, income 19999.99, distance 0, disability 0 and 2 siblings return NONE")
    void tc043() {
        // Arrange
        Student student = new Student(5.0, 19999.99, 0.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-044: GPA 8.45, income 0, distance 50.1, disability 33 and 3 siblings return RESIDENCE")
    void tc044() {
        // Arrange
        Student student = new Student(8.45, 0.0, 50.1, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC-045: GPA 0, income 20000, distance 50.1, disability 32 and 3 siblings return NONE")
    void tc045() {
        // Arrange
        Student student = new Student(0.0, 20000.0, 50.1, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-046: GPA 10, income 14999.99, distance 50, disability 32 and 2 siblings return EXCELLENCE")
    void tc046() {
        // Arrange
        Student student = new Student(10.0, 14999.99, 50.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-047: GPA 6.5, income 29999.99, distance 50, disability 32 and 2 siblings return NONE")
    void tc047() {
        // Arrange
        Student student = new Student(6.5, 29999.99, 50.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-048: GPA 8.5, income 15000, distance 50.1, disability 0 and 3 siblings return EXCELLENCE")
    void tc048() {
        // Arrange
        Student student = new Student(8.5, 15000.0, 50.1, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-049: GPA 8.4, income 15000, distance 50, disability 0 and 2 siblings return NONE")
    void tc049() {
        // Arrange
        Student student = new Student(8.4, 15000.0, 50.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-050: GPA 8.45, income 29999.99, distance 50, disability 0 and 2 siblings return NONE")
    void tc050() {
        // Arrange
        Student student = new Student(8.45, 29999.99, 50.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-051: GPA 4.9, income 0, distance 0, disability 33 and 2 siblings return NONE")
    void tc051() {
        // Arrange
        Student student = new Student(4.9, 0.0, 0.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-052: GPA 6.4, income 19999.99, distance 0, disability 32 and 3 siblings return NONE")
    void tc052() {
        // Arrange
        Student student = new Student(6.4, 19999.99, 0.0, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-053: GPA 5.0, income 0, distance 50.1, disability 32 and 2 siblings return NONE")
    void tc053() {
        // Arrange
        Student student = new Student(5.0, 0.0, 50.1, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-054: GPA 0, income 29999.99, distance 50, disability 0 and 3 siblings return NONE")
    void tc054() {
        // Arrange
        Student student = new Student(0.0, 29999.99, 50.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-055: GPA 6.5, income 14999.99, distance 0, disability 33 and 2 siblings return INCLUSION")
    void tc055() {
        // Arrange
        Student student = new Student(6.5, 14999.99, 0.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-056: GPA 10, income 30000, distance 50.1, disability 0 and 3 siblings return NONE")
    void tc056() {
        // Arrange
        Student student = new Student(10.0, 30000.0, 50.1, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-057: GPA 6.4, income 20000, distance 50.1, disability 0 and 3 siblings return NONE")
    void tc057() {
        // Arrange
        Student student = new Student(6.4, 20000.0, 50.1, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-058: GPA 8.5, income 30000, distance 0, disability 32 and 2 siblings return NONE")
    void tc058() {
        // Arrange
        Student student = new Student(8.5, 30000.0, 0.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-059: GPA 8.4, income 14999.99, distance 0, disability 33 and 2 siblings return INCLUSION")
    void tc059() {
        // Arrange
        Student student = new Student(8.4, 14999.99, 0.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-060: GPA 5.0, income 20000, distance 50, disability 0 and 3 siblings return NONE")
    void tc060() {
        // Arrange
        Student student = new Student(5.0, 20000.0, 50.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-061: GPA 10, income 15000, distance 50.1, disability 0 and 3 siblings return EXCELLENCE")
    void tc061() {
        // Arrange
        Student student = new Student(10.0, 15000.0, 50.1, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-062: GPA 8.5, income 19999.99, distance 50.1, disability 0 and 2 siblings return EXCELLENCE")
    void tc062() {
        // Arrange
        Student student = new Student(8.5, 19999.99, 50.1, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-063: GPA 4.9, income 20000, distance 50.1, disability 33 and 2 siblings return NONE")
    void tc063() {
        // Arrange
        Student student = new Student(4.9, 20000.0, 50.1, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-064: GPA 8.45, income 19999.99, distance 50.1, disability 33 and 2 siblings return RESIDENCE")
    void tc064() {
        // Arrange
        Student student = new Student(8.45, 19999.99, 50.1, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC-065: GPA 6.5, income 0, distance 50.1, disability 32 and 2 siblings return RESIDENCE")
    void tc065() {
        // Arrange
        Student student = new Student(6.5, 0.0, 50.1, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC-066: GPA 6.4, income 29999.99, distance 0, disability 32 and 2 siblings return NONE")
    void tc066() {
        // Arrange
        Student student = new Student(6.4, 29999.99, 0.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-067: GPA 0, income 15000, distance 0, disability 0 and 2 siblings return NONE")
    void tc067() {
        // Arrange
        Student student = new Student(0.0, 15000.0, 0.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-068: GPA 6.4, income 14999.99, distance 50, disability 0 and 2 siblings return NONE")
    void tc068() {
        // Arrange
        Student student = new Student(6.4, 14999.99, 50.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-069: GPA 8.4, income 30000, distance 0, disability 33 and 3 siblings return INCLUSION")
    void tc069() {
        // Arrange
        Student student = new Student(8.4, 30000.0, 0.0, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-070: GPA 4.9, income 29999.99, distance 50, disability 33 and 3 siblings return NONE")
    void tc070() {
        // Arrange
        Student student = new Student(4.9, 29999.99, 50.0, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-071: GPA 4.9, income 19999.99, distance 50.1, disability 0 and 2 siblings return NONE")
    void tc071() {
        // Arrange
        Student student = new Student(4.9, 19999.99, 50.1, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-072: GPA 8.45, income 14999.99, distance 50, disability 33 and 3 siblings return LARGE_FAMILY")
    void tc072() {
        // Arrange
        Student student = new Student(8.45, 14999.99, 50.0, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.LARGE_FAMILY, result);
    }

    @Test
    @DisplayName("TC-073: GPA 6.5, income 15000, distance 50, disability 32 and 3 siblings return NONE")
    void tc073() {
        // Arrange
        Student student = new Student(6.5, 15000.0, 50.0, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-074: GPA 8.45, income 20000, distance 0, disability 33 and 3 siblings return INCLUSION")
    void tc074() {
        // Arrange
        Student student = new Student(8.45, 20000.0, 0.0, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-075: GPA 0, income 30000, distance 0, disability 32 and 2 siblings return NONE")
    void tc075() {
        // Arrange
        Student student = new Student(0.0, 30000.0, 0.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-076: GPA 0, income 0, distance 50, disability 32 and 2 siblings return NONE")
    void tc076() {
        // Arrange
        Student student = new Student(0.0, 0.0, 50.0, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-077: GPA 5.0, income 30000, distance 50.1, disability 0 and 2 siblings return NONE")
    void tc077() {
        // Arrange
        Student student = new Student(5.0, 30000.0, 50.1, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-078: GPA 10, income 0, distance 50.1, disability 32 and 2 siblings return EXCELLENCE")
    void tc078() {
        // Arrange
        Student student = new Student(10.0, 0.0, 50.1, 32, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-079: GPA 10, income 29999.99, distance 0, disability 32 and 3 siblings return EXCELLENCE")
    void tc079() {
        // Arrange
        Student student = new Student(10.0, 29999.99, 0.0, 32, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-080: GPA 8.4, income 20000, distance 0, disability 0 and 3 siblings return NONE")
    void tc080() {
        // Arrange
        Student student = new Student(8.4, 20000.0, 0.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-081: GPA 8.4, income 19999.99, distance 50, disability 33 and 2 siblings return INCLUSION")
    void tc081() {
        // Arrange
        Student student = new Student(8.4, 19999.99, 50.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-082: GPA 8.5, income 0, distance 50, disability 33 and 3 siblings return EXCELLENCE")
    void tc082() {
        // Arrange
        Student student = new Student(8.5, 0.0, 50.0, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-083: GPA 8.5, income 14999.99, distance 50, disability 0 and 3 siblings return EXCELLENCE")
    void tc083() {
        // Arrange
        Student student = new Student(8.5, 14999.99, 50.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-084: GPA 5.0, income 29999.99, distance 0, disability 33 and 2 siblings return INCLUSION")
    void tc084() {
        // Arrange
        Student student = new Student(5.0, 29999.99, 0.0, 33, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-085: GPA 6.4, income 15000, distance 50, disability 33 and 3 siblings return INCLUSION")
    void tc085() {
        // Arrange
        Student student = new Student(6.4, 15000.0, 50.0, 33, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-086: GPA 0, income 19999.99, distance 50.1, disability 0 and 3 siblings return NONE")
    void tc086() {
        // Arrange
        Student student = new Student(0.0, 19999.99, 50.1, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-087: GPA 5.0, income 14999.99, distance 50, disability 0 and 2 siblings return NONE")
    void tc087() {
        // Arrange
        Student student = new Student(5.0, 14999.99, 50.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-088: GPA 6.5, income 20000, distance 50.1, disability 0 and 2 siblings return NONE")
    void tc088() {
        // Arrange
        Student student = new Student(6.5, 20000.0, 50.1, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-089: GPA 4.9, income 15000, distance 50, disability 0 and 2 siblings return NONE")
    void tc089() {
        // Arrange
        Student student = new Student(4.9, 15000.0, 50.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-090: GPA 9, income 1000, distance 60, disability 40 and 4 siblings return EXCELLENCE")
    void tc090() {
        // Arrange
        Student student = new Student(9.0, 1000.0, 60.0, 40, 4);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-091: GPA 7, income 1000, distance 60, disability 40 and 4 siblings return RESIDENCE")
    void tc091() {
        // Arrange
        Student student = new Student(7.0, 1000.0, 60.0, 40, 4);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC-092: GPA 6, income 1000, distance 60, disability 40 and 4 siblings return LARGE_FAMILY")
    void tc092() {
        // Arrange
        Student student = new Student(6.0, 1000.0, 60.0, 40, 4);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.LARGE_FAMILY, result);
    }

    @Test
    @DisplayName("TC-093: GPA 9, income 40000, distance 60, disability 40 and 4 siblings return INCLUSION")
    void tc093() {
        // Arrange
        Student student = new Student(9.0, 40000.0, 60.0, 40, 4);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-094: GPA 9, income 1000, distance 0, disability 0 and 0 siblings return EXCELLENCE")
    void tc094() {
        // Arrange
        Student student = new Student(9.0, 1000.0, 0.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.EXCELLENCE, result);
    }

    @Test
    @DisplayName("TC-095: GPA 8.4, income 1000, distance 0, disability 0 and 0 siblings return NONE")
    void tc095() {
        // Arrange
        Student student = new Student(8.4, 1000.0, 0.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-096: GPA 9, income 30000, distance 0, disability 0 and 0 siblings return NONE")
    void tc096() {
        // Arrange
        Student student = new Student(9.0, 30000.0, 0.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-097: GPA 7, income 1000, distance 60, disability 0 and 0 siblings return RESIDENCE")
    void tc097() {
        // Arrange
        Student student = new Student(7.0, 1000.0, 60.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.RESIDENCE, result);
    }

    @Test
    @DisplayName("TC-098: GPA 6.4, income 1000, distance 60, disability 0 and 0 siblings return NONE")
    void tc098() {
        // Arrange
        Student student = new Student(6.4, 1000.0, 60.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-099: GPA 7, income 20000, distance 60, disability 0 and 0 siblings return NONE")
    void tc099() {
        // Arrange
        Student student = new Student(7.0, 20000.0, 60.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-100: GPA 7, income 1000, distance 50, disability 0 and 0 siblings return NONE")
    void tc100() {
        // Arrange
        Student student = new Student(7.0, 1000.0, 50.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-101: GPA 8.5, income 30000, distance 60, disability 0 and 0 siblings return NONE")
    void tc101() {
        // Arrange
        Student student = new Student(8.5, 30000.0, 60.0, 0, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-102: GPA 5.0, income 1000, distance 0, disability 0 and 3 siblings return LARGE_FAMILY")
    void tc102() {
        // Arrange
        Student student = new Student(5.0, 1000.0, 0.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.LARGE_FAMILY, result);
    }

    @Test
    @DisplayName("TC-103: GPA 4.9, income 1000, distance 0, disability 0 and 3 siblings return NONE")
    void tc103() {
        // Arrange
        Student student = new Student(4.9, 1000.0, 0.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-104: GPA 5.0, income 15000, distance 0, disability 0 and 3 siblings return NONE")
    void tc104() {
        // Arrange
        Student student = new Student(5.0, 15000.0, 0.0, 0, 3);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-105: GPA 5.0, income 1000, distance 0, disability 0 and 2 siblings return NONE")
    void tc105() {
        // Arrange
        Student student = new Student(5.0, 1000.0, 0.0, 0, 2);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-106: GPA 5.0, income 40000, distance 0, disability 33 and 0 siblings return INCLUSION")
    void tc106() {
        // Arrange
        Student student = new Student(5.0, 40000.0, 0.0, 33, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.INCLUSION, result);
    }

    @Test
    @DisplayName("TC-107: GPA 5.0, income 40000, distance 0, disability 32 and 0 siblings return NONE")
    void tc107() {
        // Arrange
        Student student = new Student(5.0, 40000.0, 0.0, 32, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }

    @Test
    @DisplayName("TC-108: GPA 4.9, income 40000, distance 0, disability 33 and 0 siblings return NONE")
    void tc108() {
        // Arrange
        Student student = new Student(4.9, 40000.0, 0.0, 33, 0);

        // Act
        Scholarship result = selector.select(student);

        // Assert
        assertEquals(Scholarship.NONE, result);
    }
}
