package org.example.traffic.util;

import com.opencsv.CSVReader;
import org.example.traffic.model.TrafficRecord;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReaderUtil {

    public static List<TrafficRecord> loadData(String path) {
        List<TrafficRecord> records = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {

            String[] line;
            reader.readNext(); // Skip header

            while ((line = reader.readNext()) != null) {

                String time = line[0]; // timestamp

                // traffic volume = total kendaraan masuk dari 4 arah
                int trafficVolume =
                        Integer.parseInt(line[4]) +
                                Integer.parseInt(line[5]) +
                                Integer.parseInt(line[6]) +
                                Integer.parseInt(line[7]);

                // occupancy rate gunakan phase duration (0–180 detik)
                double occupancyRate = Double.parseDouble(line[3]);

                // CSV tidak punya cuaca → isi default
                String weather = "Clear";

                TrafficRecord tr = new TrafficRecord(
                        time,
                        trafficVolume,
                        occupancyRate,
                        weather
                );

                records.add(tr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return records;
    }
}
