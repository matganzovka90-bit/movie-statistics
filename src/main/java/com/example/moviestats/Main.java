package com.example.moviestats;

import com.example.moviestats.model.Movie;
import com.example.moviestats.parser.JsonParser;
import com.example.moviestats.statistic.StatisticCreator;
import com.example.moviestats.xml.XmlStatisticsWriter;
import com.example.moviestats.jsonFinder.JsoneFileFinder;

import java.io.File;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        JsoneFileFinder finder = new JsoneFileFinder();
        JsonParser parser = new JsonParser();
        StatisticCreator stats = new StatisticCreator();

        int nThreads = 8;

        List<File> findedFiles = finder.findJsoneFiles(args[0]);

        long start = System.currentTimeMillis();
        List<Movie> movies = parser.parseInThreads(findedFiles, nThreads);
        long end = System.currentTimeMillis();

        Map<String, Integer> statistic = stats.calculateStatisticByAtribute(movies, args[1]);

        long time = end - start;
        System.out.println("Parsing time with " + nThreads + " thread(s): " + time + " ms");
        XmlStatisticsWriter.writeStatistics(statistic, args[1]);
    }
}
