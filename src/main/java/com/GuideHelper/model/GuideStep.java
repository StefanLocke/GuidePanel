package com.GuideHelper.model;

public class GuideStep {

    public String text;
    public String id;
    public Boolean completed;
    public Type type;



    public enum Type {
        STEP,
        SECTION,
        IMAGE
    }
}
