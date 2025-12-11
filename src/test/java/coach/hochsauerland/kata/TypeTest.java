package coach.hochsauerland.kata;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class TypeTest {

    @ParameterizedTest
    @ValueSource(strings = {"MINE", "SAFE", "LANDSCAPE"})
    void allTypesAvailable(final String input) {
        Type.valueOf(input);
    }

}