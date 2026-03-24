package com.GuideHelper.ui;

import com.GuideHelper.GuideService;
import com.GuideHelper.model.Guide;

import javax.swing.*;

public class DialogService {
    public static String showJsonImportDialog(JPanel parent) {
        JTextArea textArea = new JTextArea(10, 40);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);

        int result = JOptionPane.showConfirmDialog(
                parent,
                scrollPane,
                "Paste the JSON content here",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            return textArea.getText();
        }

        return null; // user cancelled
    }

    public static void showJSONImportError(JPanel parent){
        JOptionPane.showMessageDialog(
                parent,
                "Not Able to Import this JSON",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static void exportGuideToJson(JPanel parent,Guide g){
        String guideAsJson = GuideService.guideToJSON(g);

        JTextArea textArea = new JTextArea(guideAsJson);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 200));

        JOptionPane.showMessageDialog(
                parent,
                scrollPane,
                "Message",
                JOptionPane.INFORMATION_MESSAGE
        );





    }
}
