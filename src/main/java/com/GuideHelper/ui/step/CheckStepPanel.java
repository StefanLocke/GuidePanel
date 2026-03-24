package com.GuideHelper.ui.step;

import com.GuideHelper.model.Guide;
import com.GuideHelper.GuideService;
import com.GuideHelper.model.GuideStep;
import com.GuideHelper.ui.GuidePanel;
import lombok.extern.slf4j.Slf4j;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.font.TextAttribute;
import java.util.Map;

@Slf4j
public class CheckStepPanel extends StepPanel {


    SectionStepPanel parent;

    public CheckStepPanel(
            GuidePanel parentPanel,
            Guide guide,
            GuideStep step,
            SectionStepPanel parent
    ) {
        super(parentPanel,guide,step);
        this.parent = parent;
        this.setLayout(new BorderLayout());
        JCheckBox cb = new JCheckBox();

        cb.setText("<html>" + step.text + "</html>");

        cb.setSelected(step.completed);
        add(cb);

        Color defaultcb = cb.getForeground();

        if (step.completed) {
            cb.setForeground(cb.getForeground().darker());
        } else {
            cb.setForeground(defaultcb);
        }


        cb.addActionListener(e ->{

            Map attr = cb.getFont().getAttributes();

            attr.put(TextAttribute.STRIKETHROUGH,
                    cb.isSelected() ? TextAttribute.STRIKETHROUGH_ON : false);


            if (cb.isSelected()) {

                cb.setForeground(cb.getForeground().darker());
                step.completed = true;
            } else {
                cb.setForeground(defaultcb);
                step.completed = false;

            }
            if (parent != null) {
                parent.updateCounter();
            }
           GuideService.saveData();
        });

        cb.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseReleased(MouseEvent e) {
                log.info(e.toString());
                if (e.isPopupTrigger()) {
                    JPopupMenu menu = new JPopupMenu();
                    JMenuItem item = new JMenuItem("Convert to section start");
                    item.addActionListener(e1 -> {
                        step.type = GuideStep.Type.SECTION;
                        GuideService.saveData();
                        parentPanel.refreshDisplay();
                    });
                    menu.add(item);
                    menu.show(e.getComponent(), e.getX(), e.getY());
                }
                super.mouseReleased(e);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                log.info(e.toString());
                if (e.isPopupTrigger()) {
                    JPopupMenu menu = new JPopupMenu();
                    JMenuItem item = new JMenuItem("Convert to section start");
                    item.addActionListener(e1 -> {
                        step.type = GuideStep.Type.SECTION;
                        GuideService.saveData();
                    });
                    menu.add(item);
                    menu.show(e.getComponent(), e.getX(), e.getY());
                }
                super.mousePressed(e);
            }
        });


    }
}


