package app;

public class AppMain {
    public static TestWordState process(String input) {
        if (input == null) {
            return TestWordState.START;
        }

        TestWordState state = TestWordState.START;

        for (char character : input.toCharArray()) {
            state = nextState(state, character);
            if (state == TestWordState.FOUND) {
                break;
            }
        }
        return state;
    }

    private static TestWordState nextState(TestWordState state, char character) {
        switch (state) {
            case P1:
                if (character == 'E') {
                    return TestWordState.P2;
                }
                break;
            case P2:
                if (character == 'S') {
                    return TestWordState.P3;
                }
                break;
            case P3:
                if (character == 'T') {
                    return TestWordState.FOUND;
                }
                break;
            case FOUND:
                return TestWordState.FOUND;
        }

        if (character == 'T') {
            return TestWordState.P1;
        }
        return TestWordState.START;
    }

    public static String finalState(TestWordState state) {
        if (state == TestWordState.FOUND) {
            return "F";
        }
        return String.valueOf(state.ordinal());
    }
}