package com.boo4er;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;


public class CreatePlayerNameTest {
    @Test
    void throwExceptionWhenPlayerNameTheSame() {
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName("Ivan", "Ivan"));
    }

    @Test
    void throwExceptionWhenSecondPlayerNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName("Ivan", ""));
    }

    @Test
    void throwExceptionWhenFirstNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName("", "Petr"));
    }

    @Test
    void throwExceptionWhenFirstPlayerNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName(null, "Petr"));
    }

    @Test
    void throwExceptionWhenSecondPlayerNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName("Ivan", null));
    }

    @Test
    void throwExceptionWhenFirstPlayerNameAndSecondPlayerNameDifferentCase(){
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName("Ivan", "ivan"));
    }

    @Test
    void throwExceptionWhenSecondPlayerNameIsSpaces() {
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName("Ivan", "   "));
    }

    @Test
    void throwExceptionWhenFirstPlayerNameIsSpaces() {
        assertThrows(IllegalArgumentException.class, () -> new CreatePlayerName("   ", "Petr"));
    }
}
