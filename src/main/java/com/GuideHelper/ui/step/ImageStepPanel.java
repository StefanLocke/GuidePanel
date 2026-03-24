package com.GuideHelper.ui.step;

import com.GuideHelper.model.Guide;
import com.GuideHelper.model.GuideStep;
import com.GuideHelper.ui.GuidePanel;

import javax.swing.*;

public class ImageStepPanel extends StepPanel {
    public ImageStepPanel(
            GuidePanel parentPanel,
            Guide guide,
            GuideStep step
    ) {

        super(parentPanel,guide,step);
        JLabel label = new JLabel(step.text);
        add(label);
    }
}
