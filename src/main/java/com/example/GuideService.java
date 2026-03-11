package com.example;


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class GuideService {



    static Guide loadcsv(String title,String path){

        int counter = 0;
        Guide guide = new Guide();
        guide.text = title;

        LinkedList<GuideStep> steps = new LinkedList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line = null;
            while ((line = br.readLine()) != null) {
                // use comma as separator
                String[] cols = line.split(";");
                GuideStep step = new GuideStep();
                step.text = cols[0];
                step.id = counter + "";
                counter++;

                step.completed = false;
                steps.add(step);

            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        guide.steps = steps;

        return guide;
    }
}
