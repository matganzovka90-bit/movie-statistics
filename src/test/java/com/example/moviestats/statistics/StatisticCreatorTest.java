package com.example.moviestats.statistics;

import com.example.moviestats.model.Movie;
import com.example.moviestats.statistic.StatisticCreator;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class StatisticCreatorTest {

    @Test
    public void testStatisticGenre() {
        List<Movie> movies = Arrays.asList(
          new Movie("Romeo and Juliet", "William Shakespeare", 1597, "Romance, Tragedy"),
                new Movie("Pride and Prejudice", "Jane Austen", 1813, "Romance"),
                new Movie("1984", "George Orwell", 1949, "Dystopian")
        );

        StatisticCreator stats = new StatisticCreator();
        Map<String, Integer> map = stats.calculateStatisticByAtribute(movies, "genre");

        assertNotNull(map);
        assertEquals(2, map.get("Romance"));
        assertEquals(1, map.get("Tragedy"));
        assertEquals(1, map.get("Dystopian"));

    }

    @Test
    void testStatisticByDirector() {
        List<Movie> movies = Arrays.asList(
                new Movie("Romeo and Juliet", "William Shakespeare", 1597, "Romance, Tragedy"),
                new Movie("Hamlet", "William Shakespeare", 1603, "Tragedy"),
                new Movie("1984", "George Orwell", 1949, "Dystopian")
        );

        StatisticCreator stats = new StatisticCreator();
        Map<String, Integer> map = stats.calculateStatisticByAtribute(movies, "director");

        assertNotNull(map);
        assertEquals(2, map.get("William Shakespeare"));
        assertEquals(1, map.get("George Orwell"));
        assertEquals(2, map.size());
    }

    @Test
    void testStatisticByYearPublished() {
        List<Movie> movies = Arrays.asList(
                new Movie("Romeo and Juliet", "William Shakespeare", 1597, "Romance, Tragedy"),
                new Movie("MovieStart", "director", 1597, "Tragedy"),
                new Movie("1984", "George Orwell", 1949, "Dystopian")
        );

        StatisticCreator stats = new StatisticCreator();
        Map<String, Integer> map = stats.calculateStatisticByAtribute(movies, "year");

        assertNotNull(map);
        assertEquals(2, map.get("1597"));
        assertEquals(1, map.get("1949"));
    }
}
