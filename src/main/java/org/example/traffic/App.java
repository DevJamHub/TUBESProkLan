package org.example.traffic;

import org.example.traffic.gui.TrafficGUI;
import org.example.traffic.model.TrafficRecord;
import org.example.traffic.util.CSVReaderUtil;

import javax.swing.*;
import java.util.List;

public class App {

    public static void main(String[] args) {

        //Load data resource
        List<TrafficRecord> data =
                CSVReaderUtil.loadData("src/main/resources/traffic_optimization.csv");

        SwingUtilities.invokeLater(() -> {
            new TrafficGUI(data).setVisible(true);
        });
    }
}
