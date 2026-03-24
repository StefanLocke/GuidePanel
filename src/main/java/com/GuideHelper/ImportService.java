package com.GuideHelper;

import com.GuideHelper.model.Guide;
import com.GuideHelper.model.GuideStep;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class ImportService {

    public static Guide loadBasicCsv(String title, String path) {

        Guide guide = new Guide();
        guide.text = title;

        LinkedList<GuideStep> steps = new LinkedList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line = null;
            while ((line = br.readLine()) != null) {


                GuideStep step = new GuideStep();
                step.text = line;
                step.type = GuideStep.Type.STEP;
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

    public static Guide loadJson(String title, String path) {
        String jsonString = "";

        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line = null;
            while ((line = br.readLine()) != null) {
                jsonString = jsonString + line;
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        Guide guide = GuideService.guideFromJSON(jsonString);

        return guide;
    }

}
