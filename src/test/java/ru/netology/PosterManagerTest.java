package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PosterManagerTest {

    PosterManager manager = new PosterManager();

    @Test
    void shouldFindAllWhenEmpty() {
        String[] expected = {};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddOneMovie() {
        manager.add("A");

        String[] expected = {"A"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddSeveralMovies() {
        manager.add("A");
        manager.add("B");
        manager.add("C");

        String[] expected = {"A", "B", "C"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllAboveDefaultLimit() {
        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");
        manager.add("E");
        manager.add("F");
        manager.add("G");

        String[] expected = {"A", "B", "C", "D", "E", "F", "G"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddDuplicateMovies() {
        manager.add("A");
        manager.add("A");

        String[] expected = {"A", "A"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllAboveCustomLimit() {
        PosterManager manager = new PosterManager(3);

        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");
        manager.add("E");

        String[] expected = {"A", "B", "C", "D", "E"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastWhenEmpty() {
        String[] expected = {};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastWhenOneMovie() {
        manager.add("A");

        String[] expected = {"A"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastBelowDefaultLimit() {
        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");

        String[] expected = {"D", "C", "B", "A"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastAtDefaultLimit() {
        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");
        manager.add("E");

        String[] expected = {"E", "D", "C", "B", "A"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastAboveDefaultLimit() {
        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");
        manager.add("E");
        manager.add("F");

        String[] expected = {"F", "E", "D", "C", "B"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastFiveOfSevenMovies() {
        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");
        manager.add("E");
        manager.add("F");
        manager.add("G");

        String[] expected = {"G", "F", "E", "D", "C"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastWhenEmptyWithCustomLimit() {
        PosterManager manager = new PosterManager(3);

        String[] expected = {};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastBelowCustomLimit() {
        PosterManager manager = new PosterManager(3);

        manager.add("A");
        manager.add("B");

        String[] expected = {"B", "A"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastAtCustomLimit() {
        PosterManager manager = new PosterManager(3);

        manager.add("A");
        manager.add("B");
        manager.add("C");

        String[] expected = {"C", "B", "A"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastAboveCustomLimit() {
        PosterManager manager = new PosterManager(3);

        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");

        String[] expected = {"D", "C", "B"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastWithLimitSeven() {
        PosterManager manager = new PosterManager(7);

        manager.add("A");
        manager.add("B");
        manager.add("C");
        manager.add("D");
        manager.add("E");
        manager.add("F");
        manager.add("G");
        manager.add("H");

        String[] expected = {"H", "G", "F", "E", "D", "C", "B"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastWithLimitOne() {
        PosterManager manager = new PosterManager(1);

        manager.add("A");
        manager.add("B");
        manager.add("C");

        String[] expected = {"C"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldNotChangeMoviesAfterFindLast() {
        manager.add("A");
        manager.add("B");
        manager.add("C");

        manager.findLast();

        String[] expected = {"A", "B", "C"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldProtectInternalArray() {
        manager.add("A");
        manager.add("B");

        String[] movies = manager.findAll();
        movies[0] = "C";

        String[] expected = {"A", "B"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }
}