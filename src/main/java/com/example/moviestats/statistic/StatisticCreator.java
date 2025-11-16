package com.example.moviestats.statistic;

import com.example.moviestats.model.Movie;

import java.util.*;
import java.util.stream.Collectors;

public class StatisticCreator {

    public Map<String, Integer> calculateStatisticByAtribute(List<Movie> movies, String attribute) {
        Map<String, Integer> counts = new HashMap<>();

        for(Movie movie : movies) {
            switch(attribute) {
                case "director" -> addCount(counts, movie.getDirector());
                case "year" -> addCount(counts, String.valueOf(movie.getYear()));
                case "genre" -> {
                    String[] genres = movie.getGenres().split(",");
                    for(String genre : genres) {
                        addCount(counts, genre.trim());
                    }
                }

                default -> throw new IllegalArgumentException("Unknown attribute: " + attribute);
            }
        }

        return sortDesc(counts);
    }

    private void addCount(Map<String, Integer> counts, String key) {
        if(key == null || key.trim().isEmpty()) return;

        Integer current = counts.get(key);
        if(current == null) {
            counts.put(key, 1);
        }
        else {
            counts.put(key, current + 1);
        }

    }

    private Map<String, Integer> sortDesc(Map<String, Integer> unsortMap) {
        return unsortMap.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }
}
