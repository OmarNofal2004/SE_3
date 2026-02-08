import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    

    @Test
    public void score_95_shouldBe_A() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.getLetterGrade(95));
    }

    @Test
    public void score_85_shouldBe_B() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("B", calc.getLetterGrade(85));
    }

    @Test
    public void boundary_100_shouldBe_A() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.getLetterGrade(100));
    }

    @Test
    public void boundary_0_shouldBe_F() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("F", calc.getLetterGrade(0));
    }

    

    @Test
    public void score_75_shouldPass() {
        GradeCalculator calc = new GradeCalculator();
        assertTrue(calc.isPassing(75));
    }

    @Test
    public void score_55_shouldFail() {
        GradeCalculator calc = new GradeCalculator();
        assertFalse(calc.isPassing(55));
    }

    @Test
    public void boundary_60_shouldPass() {
        GradeCalculator calc = new GradeCalculator();
        assertTrue(calc.isPassing(60));
    }

    

    @Test
    public void average_of_100_and_0_shouldBe_50() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals(50.0, calc.calculateAverage(new double[]{100, 0}), 0.0001);
    }

    @Test
    public void average_of_90_80_70_shouldBe_80() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals(80.0, calc.calculateAverage(new double[]{90, 80, 70}), 0.0001);
    }

    @Test
    public void empty_array_shouldThrowException() {
        GradeCalculator calc = new GradeCalculator();
        assertThrows(IllegalArgumentException.class, () -> calc.calculateAverage(new double[]{}));
    }
}
