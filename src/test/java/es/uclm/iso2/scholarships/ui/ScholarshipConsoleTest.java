package es.uclm.iso2.scholarships.ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * JUnit tests of {@link ScholarshipConsole}: cases TC-109 to TC-115 of the test design of Step 2
 * ({@code TW.02.01-test-design.md}, section 8), which exercise {@code run(InputStream, PrintStream)} and {@code main}.
 *
 * <p>One method per case (rule 17 of AGENTS.md). The keyboard is simulated with a {@link ByteArrayInputStream} and the
 * questions, the messages and the result are captured from a {@link ByteArrayOutputStream}. The console has no
 * business rules (D-008): these tests check what it reads and what it writes, not the scholarship rules.
 */
class ScholarshipConsoleTest {

    /** End of a line of the output; the console uses the line separator of the platform. */
    private static final String NL = System.lineSeparator();

    private static final String GPA_QUESTION = "GPA: ";
    private static final String INCOME_QUESTION = "Family income (euros): ";
    private static final String DISTANCE_QUESTION = "Distance to the campus (km): ";
    private static final String DISABILITY_QUESTION = "Degree of disability (%): ";
    private static final String SIBLINGS_QUESTION = "Number of siblings: ";

    /** The five questions, in the order of the constructor of {@link es.uclm.iso2.scholarships.domain.Student}. */
    private static final String FIVE_QUESTIONS =
            GPA_QUESTION + INCOME_QUESTION + DISTANCE_QUESTION + DISABILITY_QUESTION + SIBLINGS_QUESTION;

    /** The result shown for a student who meets the rule of Excellence (Q7: only the category). */
    private static final String EXCELLENCE_RESULT = "Scholarship: EXCELLENCE";

    /** The message shown when the input ends before the five data are typed. */
    private static final String END_OF_INPUT = "The input ended before all the data were typed.";

    /**
     * Runs the console with the given input and returns everything it writes.
     *
     * @param input the lines typed by the user, separated by {@code \n}
     * @return the questions, the messages and the result written by the console
     */
    private String run(String input) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(output, true, StandardCharsets.UTF_8);

        new ScholarshipConsole().run(
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)), out);

        out.flush();
        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("TC-109: The five questions and Scholarship: EXCELLENCE with valid data")
    void tc109() {
        // Arrange
        String input = "9\n1000\n0\n0\n0\n";

        // Act
        String output = run(input);

        // Assert
        assertEquals(FIVE_QUESTIONS + EXCELLENCE_RESULT + NL, output);
    }

    @Test
    @DisplayName("TC-110: Text where a decimal is expected is reported and the GPA is asked again")
    void tc110() {
        // Arrange
        String input = "abc\n9\n1000\n0\n0\n0\n";

        // Act
        String output = run(input);

        // Assert
        assertEquals(GPA_QUESTION
                + "\"abc\" is not a number, try again (use a dot for decimals, for example 7.5)." + NL
                + FIVE_QUESTIONS + EXCELLENCE_RESULT + NL, output);
    }

    @Test
    @DisplayName("TC-111: Text where a whole number is expected is reported and the disability is asked again")
    void tc111() {
        // Arrange
        String input = "9\n1000\n0\nx\n0\n0\n";

        // Act
        String output = run(input);

        // Assert
        assertEquals(GPA_QUESTION + INCOME_QUESTION + DISTANCE_QUESTION + DISABILITY_QUESTION
                + "\"x\" is not a whole number, try again." + NL
                + DISABILITY_QUESTION + SIBLINGS_QUESTION + EXCELLENCE_RESULT + NL, output);
    }

    @Test
    @DisplayName("TC-112: Data rejected by the domain are reported and the five questions are asked again")
    void tc112() {
        // Arrange
        String input = "11\n1000\n0\n0\n0\n9\n1000\n0\n0\n0\n";

        // Act
        String output = run(input);

        // Assert
        assertEquals(FIVE_QUESTIONS + "GPA must be between 0 and 10" + NL
                + FIVE_QUESTIONS + EXCELLENCE_RESULT + NL, output);
    }

    @Test
    @DisplayName("TC-113: An empty input shows the GPA question and the end-of-input message")
    void tc113() {
        // Arrange
        String input = "";

        // Act
        String output = run(input);

        // Assert
        assertEquals(GPA_QUESTION + END_OF_INPUT + NL, output);
    }

    @Test
    @DisplayName("TC-114: An input that ends in the middle shows the questions read and the end-of-input message")
    void tc114() {
        // Arrange
        String input = "9\n1000\n";

        // Act
        String output = run(input);

        // Assert
        assertEquals(GPA_QUESTION + INCOME_QUESTION + DISTANCE_QUESTION + END_OF_INPUT + NL, output);
    }

    @Test
    @DisplayName("TC-115: main reads the standard input and prints Scholarship: EXCELLENCE")
    void tc115() {
        // Arrange
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(output, true, StandardCharsets.UTF_8);

        try {
            System.setIn(new ByteArrayInputStream("9\n1000\n0\n0\n0\n".getBytes(StandardCharsets.UTF_8)));
            System.setOut(out);

            // Act
            ScholarshipConsole.main(new String[0]);
        } finally {
            // Assert: the standard streams are restored whatever happens
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        out.flush();

        // Assert
        assertEquals(FIVE_QUESTIONS + EXCELLENCE_RESULT + NL, output.toString(StandardCharsets.UTF_8));
    }
}
