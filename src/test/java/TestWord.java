import app.AppMain;
import app.TestWordState;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestWord {
    @ParameterizedTest
    @CsvSource({
            "abcTESTabc, F",
            "abcTES, 3",
            "abcTE, 2",
            "abcT, 1",
            "abc, 0",
            "abcdefg, 0",
            "TEST, F",
            "TTEST, F",
            "TESTT, F",
            "TETEST, F",
            "TST, 1",
            "TEZZTESTEX, F",
            "TES, 3",
            "TEXXT, 1"
    })

    void testApp(String input, String expected) {
        TestWordState state = AppMain.process(input);
        String result = AppMain.finalState(state);
        assertEquals(expected, result);
    }
}
