package com.GuideHelper.ui;

import com.GuideHelper.ExportService;
import com.GuideHelper.GuideHelperConfig;
import com.GuideHelper.GuideService;
import com.GuideHelper.model.Guide;
import com.GuideHelper.model.GuideStep;
import net.runelite.client.ui.ColorScheme;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedList;

public class GuideSelectorMouseAdapter extends MouseAdapter {

    private final Guide guide;
    private final LinkedList<Guide> guideList;
    private final GuidePanel pluginPanel;
    private GuideHelperConfig config;

    public GuideSelectorMouseAdapter(Guide guide, LinkedList<Guide> guideList, GuidePanel pluginPanel, GuideHelperConfig config) {
        this.guide = guide;
        this.guideList = guideList;
        this.pluginPanel = pluginPanel;
        this.config = config;
    }


    @Override
    public void mousePressed(MouseEvent e) {
        if (e.isPopupTrigger()) {
            JPopupMenu menu = new GuideSelectorJPopupMenu();
            menu.show(e.getComponent(), e.getX(), e.getY());
        }
        super.mousePressed(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.isPopupTrigger()) {
            JPopupMenu menu = new GuideSelectorJPopupMenu();
            menu.show(e.getComponent(), e.getX(), e.getY());
        }
        super.mouseReleased(e);
    }

    private class GuideSelectorJPopupMenu extends JPopupMenu {
        public GuideSelectorJPopupMenu() {

            JMenuItem deleteItem = new JMenuItem("Delete Guide");
            deleteItem.setForeground( ColorScheme.PROGRESS_ERROR_COLOR);
            deleteItem.addActionListener(e1 -> {
                guideList.remove(guide);
                GuideService.saveData();
                pluginPanel.refreshDisplay();
            });
            JMenuItem exportJsontem = new JMenuItem("Export to JSON");
            exportJsontem.addActionListener(e -> {
                    DialogService.exportGuideToJson(pluginPanel,guide);
                    }
            );

            this.add(exportJsontem);
            this.add(deleteItem);

        }
    }
}
