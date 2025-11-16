package com.example.moviestats.parser;

import com.example.moviestats.model.Movie;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class JsonParser {
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Movie> parse(File file) {
        List<Movie> result = new ArrayList<>();

        try (InputStream inputStream = new FileInputStream(file)) {
            MappingIterator<Movie> it = mapper
                    .readerFor(Movie.class)
                    .readValues(inputStream);

            while (it.hasNext()) {
                result.add(it.next());
            }
        } catch (IOException e) {
            throw new RuntimeException("Помилка парсингу NDJSON: " + file.getAbsolutePath(), e);
        }

        return result;
    }

    public List<Movie> parseInThreads(List<File> files, int nTreads) {
        ExecutorService executor = Executors.newFixedThreadPool(nTreads);
        List<Future<List<Movie>>>  futures = new ArrayList<>();

        for(File file : files) {
            Future<List<Movie>> future = executor.submit(() -> parse(file));
            futures.add(future);
        }

        List<Movie> allMovies = new ArrayList<>();

        for (Future<List<Movie>> future : futures) {
            try {
                List<Movie> moviesFromFile = future.get();
                allMovies.addAll(moviesFromFile);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Парсинг перервано", e);
            } catch (ExecutionException e) {
                throw new RuntimeException("Помилка під час парсингу в одному з потоків", e.getCause());
            }
        }

        executor.shutdown();

        return allMovies;
    }
}
