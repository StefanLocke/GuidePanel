package com.GuideHelper.ui;

import com.GuideHelper.model.Guide;
import com.GuideHelper.GuideHelperConfig;
import com.GuideHelper.GuideService;
import com.GuideHelper.model.GuideStep;
import com.GuideHelper.ui.step.*;
import lombok.extern.slf4j.Slf4j;
import net.runelite.client.ui.PluginPanel;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.File;
import java.util.LinkedList;
import java.util.Random;

@Slf4j
public class GuidePanel extends PluginPanel {


    Guide currentGuide = null;
    LinkedList<Guide> guideList = null;

    JPanel bodyPanel = null;

    GuideHelperConfig config;
    public void init(GuideHelperConfig config , LinkedList<Guide> guides) {
        this.config = config;
        this.guideList = guides;

        getParent().setLayout(new BorderLayout());
        getParent().add(this, BorderLayout.NORTH);

        refreshDisplay();
    }


    public void refreshDisplay(){
        log.info("Refresh Display Called");

        removeAll();
        bodyPanel = null;

        JPanel header = buildHeader();

        add(header);
        add(new JSeparator());

        if (currentGuide != null) {
            add(displayGuidePanel(currentGuide));
        } else {
            add(buildGuideSelectorList(guideList));
        }

    }

    public JPanel buildHeader(){
        JPanel header = new JPanel();
        JPanel buttons = new JPanel();

        JButton loadCsvButton = new JButton("Load CSV");
        loadCsvButton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int returnval = chooser.showOpenDialog(this);
            if (returnval == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                Guide g = GuideService.loadCsv(file.getPath());
                this.currentGuide = g;
                refreshDisplay();
            }

        });

        JButton loadJSONButton = new JButton("Load JSON");
        loadJSONButton.addActionListener(e -> {
            String jsonGuide = DialogService.showJsonImportDialog(this);
            if (jsonGuide != null) {
                Guide guide = GuideService.guideFromJSON(jsonGuide);
                this.currentGuide = guide;
                this.guideList.add(guide);
                refreshDisplay();
            } else {
                DialogService.showJSONImportError(this);
            }
        });
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            currentGuide = null;
            refreshDisplay();
        });

        buttons.setLayout(new BoxLayout(buttons,BoxLayout.X_AXIS));
        buttons.add(loadJSONButton);
        buttons.add(loadCsvButton);
        buttons.add(backButton);

        header.setLayout(new BoxLayout(header,BoxLayout.Y_AXIS));
        header.add(buttons);
        return header;
    }



    LinkedList<StepPanel> stepPanels;
    public JPanel displayGuidePanel(Guide g) {
        stepPanels = new LinkedList<>();
        JPanel displayGuidePanel = new JPanel();
        displayGuidePanel.setLayout(new BoxLayout(displayGuidePanel, BoxLayout.Y_AXIS));

        if (g != null) {
            SectionStepPanel lastSection = null;
            for (GuideStep gs : g.steps) {
                StepPanel temp = null;
                switch (gs.type) {
                    case STEP:
                        CheckStepPanel checkPanel = new CheckStepPanel(this,currentGuide, gs, lastSection);
                        if (lastSection != null) {
                            lastSection.addStep(checkPanel);
                        } else {
                            displayGuidePanel.add(checkPanel);
                            displayGuidePanel.add(new JSeparator());
                        }
                        temp = checkPanel;
                        break;
                    case IMAGE:
                        ImageStepPanel imagePanel = new ImageStepPanel(this,currentGuide, gs);
                        displayGuidePanel.add(imagePanel);
                        displayGuidePanel.add(new JSeparator());
                        temp = imagePanel;
                        break;
                    case SECTION:
                        SectionStepPanel sectionPanel = new SectionStepPanel(this,currentGuide, gs);
                        lastSection = sectionPanel;
                        displayGuidePanel.add(sectionPanel);
                        displayGuidePanel.add(new JSeparator());
                        temp = sectionPanel;
                        break;
                }
                if (temp == null) {
                    log.error("Could not create panel for step " + gs);
                }
            }
        }
        return displayGuidePanel;
    }

    public JPanel buildGuideSelectorList(LinkedList<Guide> guides){
        JPanel guideSelectionPanel = new JPanel();
        guideSelectionPanel.setLayout(new BoxLayout(guideSelectionPanel,BoxLayout.Y_AXIS));
        for (Guide g : guides) {
            guideSelectionPanel.add(buildGuideSelector(g));
            guideSelectionPanel.add(new JSeparator());
        }
        return guideSelectionPanel;
    }

    public JPanel buildGuideSelector(Guide g) {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());


        JLabel label = new JLabel(g.text);

        label.addMouseListener(new GuideSelectorMouseAdapter(g,guideList,this,config));

        JButton button = new JButton("Open");
        button.addActionListener(e -> {
            currentGuide = g;
            refreshDisplay();
        });

        GridBagConstraints cl = new GridBagConstraints();
        cl.gridx=0;
        cl.gridy=0;
        cl.gridwidth= 2;
        cl.weightx= 2;
        //cl.fill = GridBagConstraints.HORIZONTAL;
        cl.anchor = GridBagConstraints.LINE_START;

        panel.add(label,cl);
        GridBagConstraints cc = new GridBagConstraints();
        cc.gridx=2;
        cc.gridy=0;
        cc.fill = GridBagConstraints.HORIZONTAL;
        cc.anchor = GridBagConstraints.CENTER;

        int total = 0;
        int completed = 0;
        for (GuideStep s : g.steps) {
            if (s.type == GuideStep.Type.STEP) {
                total++;

                if (s.completed) completed++;
            }

        }

        CounterLabel counter =  new CounterLabel(total,completed);

        panel.add(counter,cc);

        GridBagConstraints cb = new GridBagConstraints();
        cb.gridx=3;
        cb.gridy=0;
        //cb.fill = GridBagConstraints.HORIZONTAL;
        cb.weightx= 1.5;
        cb.anchor = GridBagConstraints.LINE_END;

        panel.add(button,cb);



        return panel;
    }


    public void addDebugBorder(JComponent panel) {
        Random rand = new Random();
        Color color = new Color(Math.abs(rand.nextInt()) % 244, Math.abs(rand.nextInt()) % 244, Math.abs(rand.nextInt()) % 244);
        Border border = new LineBorder(color);
        panel.setBorder(border);
    }

}
