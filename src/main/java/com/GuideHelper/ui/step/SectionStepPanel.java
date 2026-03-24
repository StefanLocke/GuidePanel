package com.GuideHelper.ui.step;

import com.GuideHelper.model.Guide;
import com.GuideHelper.model.GuideStep;
import com.GuideHelper.ui.CounterLabel;
import com.GuideHelper.ui.GuidePanel;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class SectionStepPanel extends StepPanel {


    JPanel titlePanel ;
    JPanel stepsPanel ;
    CounterLabel counter;
    LinkedList<StepPanel> steps;

    public SectionStepPanel(
            GuidePanel parentPanel,
            Guide guide,
            GuideStep step
    ) {
        super(parentPanel,guide,step);
        this.steps = new LinkedList<>();

        // THIS PANEL
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));



        // TITLE PANEL
        titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.X_AXIS));
        JLabel label = new JLabel("<html><b>" + step.text + "</b></html>");

        counter = new CounterLabel();

        JButton collapseButton = new JButton("Show");
        collapseButton.addActionListener(e -> {
            if (stepsPanel.isVisible()) {
                hideChildren();
                collapseButton.setText("Show");
            }
            else if (!stepsPanel.isVisible()){
                showChildren();
                collapseButton.setText("Hide");
            }
        });

        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        counter.setAlignmentX(Component.CENTER_ALIGNMENT);

        collapseButton.setAlignmentX(Component.RIGHT_ALIGNMENT);

        titlePanel.add(label);
        titlePanel.add(Box.createRigidArea(new Dimension(5,0)));
        titlePanel.add(counter);
        titlePanel.add(Box.createRigidArea(new Dimension(5,0)));
        titlePanel.add(collapseButton);

        // STEPS PANEL
        stepsPanel = new JPanel();
        stepsPanel.setVisible(false);
        stepsPanel.setLayout(new BoxLayout(stepsPanel, BoxLayout.Y_AXIS));


        add(titlePanel);
        add(stepsPanel);
    }



    public void addStep(StepPanel step) {
            this.steps.add(step);
            stepsPanel.add(step);
            stepsPanel.add(new JSeparator());
            updateCounter();

    }

    public void hideChildren(){
        stepsPanel.setVisible(false);
    }

    public void showChildren(){
        stepsPanel.setVisible(true);
    }

    public void updateCounter(){


        int total = steps.size();
        int completed = 0;
        for (StepPanel stepp : steps) {
            if (stepp.getStep().completed) completed++;
        }
        counter.setValues(total,completed);
    }
}
