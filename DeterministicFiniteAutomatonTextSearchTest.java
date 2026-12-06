package pl.edu.pw.ee.aisd2026zex8.dfa;


import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class DeterministicFiniteAutomatonTextSearchTest {

    private String createTempFile(String content) throws IOException {

        File file = File.createTempFile("dfa_test", ".txt");
        file.deleteOnExit();

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        }

        return file.getAbsolutePath();
    }

    @Test
    void shouldFindMultipleNonOverlappingOccurrences() throws IOException {
        // given
        String path = createTempFile("abcxxxabc123abc");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abc", path);

        // when
        int[] result = dfa.findAll();

        // then
        assertArrayEquals(new int[]{0, 6, 12}, result);
        assertEquals(0, dfa.findFirst());
    }


    @Test
    void shouldFindAllOverlappingSameCharacters() throws IOException {
        // given
        String path = createTempFile("aaaaa");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("aa", path);

        // when
        int[] result = dfa.findAll();

        // then
        assertArrayEquals(new int[]{0, 1, 2, 3}, result);
    }

    @Test
    void shouldHandleComplexStringContainingTheSamePattern() throws IOException {
        // given
        String path = createTempFile("abacabacaba");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abacaba", path);

        // when
        int[] result = dfa.findAll();

        // then
        assertArrayEquals(new int[]{0, 4}, result);
    }

    @Test
    void shouldFindSingleCharPattern() throws IOException {
        // given
        String path = createTempFile("ababa");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("a", path);

        // when
        int[] result = dfa.findAll();

        // then
        assertArrayEquals(new int[]{0, 2, 4}, result);
    }

    @Test
    void shouldReturnNullWhenPatternNotFound() throws IOException {
        // given
        String path = createTempFile("abcdefghi");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("xyz", path);

        // when
        int[] result = dfa.findAll();

        // then
        assertEquals(null, result);
        assertEquals(-1, dfa.findFirst());
    }

    @Test
    void shouldReturnNullWhenPatternLongerThanText() throws IOException {
        // given
        String path = createTempFile("ab");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abcdef", path);

        // when
        int[] result = dfa.findAll();

        // then
        assertEquals(null, result);
    }

    @Test
    void shouldReturnNullWhenFileIsEmpty() throws IOException {
        // given
        String path = createTempFile("");
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch("abc", path);

        // when
        int[] result = dfa.findAll();

        // then
        assertEquals(null, result);
    }

    @Test
    void shouldThrowExceptionWhenPatternIsNull() throws IOException {
        // given
        String path = createTempFile("abc");

        // when & then
        assertThrows(IllegalArgumentException.class,
                () -> new DeterministicFiniteAutomatonTextSearch(null, path));
    }
}
