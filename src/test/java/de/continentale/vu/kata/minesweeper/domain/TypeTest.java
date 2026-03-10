package de.continentale.vu.kata.minesweeper.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class TypeTest {

    @ParameterizedTest
    @ValueSource(strings = {"MINE", "SAFE", "LANDSCAPE"})
    void allTypesAvailable(final String input) {
        assertThatNoException().isThrownBy(() -> Type.valueOf(input));
    }

}