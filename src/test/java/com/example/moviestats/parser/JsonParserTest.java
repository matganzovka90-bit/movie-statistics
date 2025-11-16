package com.example.moviestats.parser;

import com.example.moviestats.model.Movie;
import com.example.moviestats.jsonFinder.JsoneFileFinder;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class JsonParserTest {

    @Test
    public void testParseMovie() {
        File file = new File("src/main/resources/forTests/test.json");
        JsonParser parser = new JsonParser();

        List<Movie> movies = parser.parse(file);

        assertNotNull(movies);
        assertEquals(3,  movies.size());
        assertEquals("Director B",  movies.get(0).getDirector());
    }

    @Test
    public void isEmpty() {
        File file = new File("src/main/resources/forTests/empty.json");

        JsonParser parser = new JsonParser();

        List<Movie> movies = parser.parse(file);

        assertTrue(movies.isEmpty());
    }

    @Test
    public void isTheSameParsing() {
        JsoneFileFinder finder = new JsoneFileFinder();
        JsonParser parser = new JsonParser();

        List<File> files = finder.findJsoneFiles("src/main/resources/forTests/");

        List<Movie> moviesLinear = new ArrayList<>();
        for(File file : files) {
            moviesLinear.addAll(parser.parse(file));
        }

        List<Movie> moviesParallel = parser.parseInThreads(files, 4);

        assertEquals(moviesLinear.size(), moviesParallel.size());

        var linearKeys = moviesLinear.stream()
                .map(m -> m.getTitle() + "|" + m.getDirector() + "|" + m.getYear())
                .collect(Collectors.toSet());

        var parallelKeys = moviesParallel.stream()
                .map(m -> m.getTitle() + "|" + m.getDirector() + "|" + m.getYear())
                .collect(Collectors.toSet());

        assertEquals(linearKeys, parallelKeys);

    }

}
