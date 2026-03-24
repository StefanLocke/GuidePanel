package com.GuideHelper;


import java.util.LinkedList;

import com.GuideHelper.model.Guide;
import com.GuideHelper.model.GuideStep;
import com.google.gson.*;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GuideService {

    private static GuideHelperConfig config;
    private static ImportService importService;

    public static void saveData(){
        config.guideData(GuideService.guidesToJSON(guideList));
    }

    static private LinkedList<Guide> guideList = null;


    /**
     * Inits the guides, loads them from config if available, if not , creates a new list
     * @param configuration
     * @return
     */
    public static LinkedList<Guide> initGuides(GuideHelperConfig configuration){
        config = configuration;
        LinkedList<Guide> guides = guidesFromJSON(config.guideData());
        if (guides != null) {
            guideList = guides;
            return guideList;
        }

        guideList = new LinkedList<>();
        return guideList;
    }


    /**
     * Creates a guide from a CSV file
     * adds the guide the to guide list
     * @param path
     * @return
     */
    public static Guide loadCsv(String path){
        Guide guide = ImportService.loadBasicCsv("Guide",path);
        guideList.add(guide);
        return guide;
    }
    public static Guide loadJson(String path) {
        Guide guide =  ImportService.loadJson("Guide",path);
        guideList.add(guide);
        return guide;
    }


    public static LinkedList<Guide> guidesFromJSON(String json){
        try {

            LinkedList<Guide> guides = new LinkedList<>();
            Gson gson = new Gson();

            JsonElement guidesOBJ = gson.fromJson(json,JsonElement.class);
            if (guidesOBJ.isJsonNull()) return guides;

            JsonArray guidesJson =guidesOBJ.getAsJsonArray();

            for (int j = 0; j < guidesJson.size(); j++) {
                JsonObject guideJSON = guidesJson.get(j).getAsJsonObject();
                Guide guide = guideFromJSON(guideJSON);
                guides.add(guide);
            }


            System.out.println("GUIDES FROM JSON : " + guides );
            guideList = guides;
            return guides;
        } catch(Exception e){
            System.err.println(e);
            return null;
        }
    }

    public static Guide guideFromJSON(String guideJSON) {
        Gson gson = new Gson();
        JsonObject guideJSONObject = gson.fromJson(guideJSON,JsonObject.class);
        return guideFromJSON(guideJSONObject);
    }

    private static Guide guideFromJSON(JsonObject guideJSON) {
        Guide guide = new Guide();

        JsonElement textElement = guideJSON.get("text");
        if (textElement != null) {
            guide.text = textElement.getAsString();
        }

        JsonArray stepsJSON = guideJSON.getAsJsonArray("steps");

        LinkedList<GuideStep> steps = new LinkedList<>();
        for (int i = 0; i < stepsJSON.size(); i++) {
            JsonObject stepJSON = stepsJSON.get(i).getAsJsonObject();
            GuideStep step = stepFromJSON(stepJSON);
            steps.add(step);
        }

        guide.steps = steps;

        return guide;
    }

    private static GuideStep stepFromJSON(JsonObject stepJSON) {
        GuideStep step = new GuideStep();
        step.text = stepJSON.get("text").getAsString();
        step.completed = stepJSON.get("completed").getAsBoolean();
        step.type = GuideStep.Type.STEP;
        JsonElement typeElement = stepJSON.get("type");
        if (typeElement != null) {
            String type = typeElement.getAsString();
            if ("STEP".equals(type)) {
                step.type = GuideStep.Type.STEP;
            } else if ("SECTION".equals(type)) {
                step.type = GuideStep.Type.SECTION;
            } else if ("IMAGE".equals(type)) {
                step.type = GuideStep.Type.IMAGE;
            }
        } else {
            step.type = GuideStep.Type.STEP;
        }
        return step;
    }

    public static String guidesToJSON(LinkedList<Guide> g) {

        Gson gson = new Gson();
        String res = gson.toJson(g);
        log.debug("guidesToJSON :\n{}", res);
        return res;
    }

    public static String guideToJSON(Guide guide) {

        Gson gson = new Gson();
        String res = gson.toJson(guide);
        log.debug("guideToJSON :\n{}", res);
        return res;
    }


}
