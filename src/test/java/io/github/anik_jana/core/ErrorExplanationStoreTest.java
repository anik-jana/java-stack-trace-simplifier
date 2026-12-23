package io.github.anik_jana.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErrorExplanationStoreTest {
    private final ErrorExplanationStore errorExplanationStore = new ErrorExplanationStore();

    @BeforeEach
    void setup() {
        errorExplanationStore.loadFromFile("exceptions.json");
    }

    @Test
    void getArrayIndexOutOfBoundsException() {
        assertEquals("You accessed an array index outside its valid range.", errorExplanationStore.getExplanation("ArrayIndexOutOfBoundsException"));
    }

    @Test
    void getClassCastException() {
        assertEquals("You attempted to cast an object to a subclass of which it is not an instance.", errorExplanationStore.getExplanation("ClassCastException"));
    }

    @Test
    void getConcurrentModificationException() {
        assertEquals("You tried to modify a collect (like ArrayList) directly while iterating over it using a for-each loop or Iterator.", errorExplanationStore.getExplanation("ConcurrentModificationException"));
    }

    @Test
    void getIllegalArgumentException() {
        assertEquals("You passed an inappropriate or invalid argument to a method.", errorExplanationStore.getExplanation("IllegalArgumentException"));
    }
}
