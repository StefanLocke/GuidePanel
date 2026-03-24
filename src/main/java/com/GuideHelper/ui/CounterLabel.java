package com.GuideHelper.ui;

import net.runelite.client.ui.ColorScheme;

import javax.swing.*;
import java.awt.*;

public class CounterLabel extends JLabel {
    int total;
    int current;

    Color defaultColor = ColorScheme.TEXT_COLOR;
    Color completedColor = ColorScheme.PROGRESS_COMPLETE_COLOR;

    public CounterLabel(int total, int current) {
        super();
        setValues(total,current);
    }

    public CounterLabel() {
        super();
        setValues(total,current);
    }

    public void setValues(int total, int current) {
        this.total = total;
        this.current = current;
        String text = current + "/" + total;
        this.setText(text);
        if (total == current) {
            setForeground(completedColor);
        } else {
            setForeground(defaultColor);
        }
    }
}
