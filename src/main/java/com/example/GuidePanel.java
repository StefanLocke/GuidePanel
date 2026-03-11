package com.example;

import lombok.extern.slf4j.Slf4j;
import net.runelite.client.ui.PluginPanel;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.util.ArrayList;
import java.util.Map;

@Slf4j
public class GuidePanel extends PluginPanel {

    void init(ExampleConfig config) {

        ArrayList<String> l = new ArrayList<String>();
        String extra = "e";
        for (int i = 1; i<50;i++) {
            extra = extra + i;
            l.add("All Settings -> " + extra);
        }





        getParent().setLayout(new BorderLayout());
        getParent().add(this, BorderLayout.NORTH);


        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        for (String s : l) {
            JPanel temp =  createStepPanel(s);
            container.add(temp);
        }


        JPanel header = new JPanel();
        JLabel title = new JLabel("Title");

        JPanel buttons = new JPanel();
        JButton loadButton = new JButton("Load");
        JButton resetButton = new JButton("Reset");
        buttons.setLayout(new BoxLayout(buttons,BoxLayout.X_AXIS));
        buttons.add(loadButton);
        buttons.add(resetButton);

        header.setLayout(new BoxLayout(header,BoxLayout.Y_AXIS));
        header.add(title);
        header.add(buttons);

        add(header);
        add(new JSeparator());
        add(container);

    }

    public void displayGuide() {

    }


    public JTextPane createStepTextPane(String text){
        JTextPane pane = new JTextPane();
        pane.setEditable(false);
        pane.setFocusable(false);
        pane.setOpaque(true);
        pane.setText(text);
        pane.setAlignmentX(SwingConstants.LEFT);
        pane.setAlignmentY(SwingConstants.TOP);

        Border border = new LineBorder(Color.BLUE);
        pane.setBorder(border);
        return pane;
    }

    public JPanel createStepPanel(String s){

        JTextPane text = createStepTextPane(s);

        JPanel temp = new JPanel();

        temp.setLayout(new BorderLayout());
        temp.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JCheckBox cb = new JCheckBox();

        Border borders = new LineBorder(Color.RED);
        cb.setBorder(borders);
        cb.setText("<html>" + s + "</html>");
        temp.add(cb);

        Color defaultjlb = text.getForeground();
        Color defaultcb = cb.getForeground();

        cb.addActionListener(e ->{
            Font f = text.getFont();
            Map attr = f.getAttributes();

            attr.put(TextAttribute.STRIKETHROUGH,
                    cb.isSelected() ? TextAttribute.STRIKETHROUGH_ON : false);

            text.setFont(f.deriveFont(attr));

            if (cb.isSelected()) {
                text.setForeground(text.getForeground().darker());
                cb.setForeground(cb.getForeground().darker());
            } else {
                text.setForeground(defaultjlb);
                cb.setForeground(defaultcb);
            }
        });

        //temp.add(text);
        //temp.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));


        return temp;

    }




    public String generateText(String step)
    {


        return step.toString();
    }

}
