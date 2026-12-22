package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScoreTest {

    private final Calculator calc = new Calculator();

    @Test
    void scoreOfFiveIsTwenty() {
        assertEquals(21, calc.score(5));
    }

    @Test
    void scoreOfZeroIsTheConstant() {
        assertEquals(10, calc.score(0));
    }

    @Test
    void scoreOfTwelveIsThirtyFour() {
        assertEquals(34, calc.score(12));
    }

    @Test
    void scoreWorksForNegativeNumbers() {
        assertEquals(4, calc.score(-3));
    }
}
