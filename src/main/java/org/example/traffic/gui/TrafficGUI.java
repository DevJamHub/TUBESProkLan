package org.example.traffic.gui;

import org.example.traffic.model.TrafficRecord;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TrafficGUI extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;

    public TrafficGUI(List<TrafficRecord> data) {
        setTitle("Traffic Optimization Viewer");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[]{
                "Time", "Traffic Volume", "Occupancy", "Weather"
        });

        for (TrafficRecord tr : data) {
            tableModel.addRow(new Object[]{
                    tr.getTime(),
                    tr.getTrafficVolume(),
                    tr.getOccupancyRate(),
                    tr.getWeather()
            });
        }

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
