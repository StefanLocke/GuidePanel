package com.GuideHelper.ui.step;

import com.GuideHelper.GuideHelperConfig;
import com.GuideHelper.model.Guide;
import com.GuideHelper.model.GuideStep;
import com.GuideHelper.ui.GuidePanel;
import lombok.Getter;
import lombok.Setter;

import javax.inject.Inject;
import javax.swing.*;

public abstract class StepPanel extends JPanel {
    @Getter
    @Setter
    Guide guide;
    @Getter
    @Setter
    GuideStep step;

    GuidePanel parentPanel;

    @Inject
    GuideHelperConfig config;

    public StepPanel(
            GuidePanel parent,
            Guide guide,
            GuideStep step

    ) {
        this.step = step;
        this.guide = guide;
        this.parentPanel = parent;
    }

}
