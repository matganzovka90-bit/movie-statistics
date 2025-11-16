package com.example.moviestats.jsonFinder;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class JsoneFileFinder {

    public List<File> findJsoneFiles(String path) {
        File directory = new File(path);
        List<File> result = new ArrayList<>();

        if(!directory.exists() || !directory.isDirectory()) {
            System.out.println("Directory does not exist or is not a directory");
            return result;
        }

        collectJsonFile(directory, result);
        return result;
    }

    private void collectJsonFile(File file, List<File> result) {
        if(file.isFile()) {
            if(file.getName().toLowerCase().endsWith(".json")) {
                result.add(file);
            }
        }

        else if(file.isDirectory()) {
            File[] childreans = file.listFiles();
            if(childreans == null) {
                return;
            }
            for(File children : childreans) {
                collectJsonFile(children, result);
            }
        }
    }
}
