import java.io.*;
import java.util.*;

public class CSVReader {

    public static List<Address> readCSV(String path) throws IOException {

        List<Address> list = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line;

        while ((line = reader.readLine()) != null) {

            if (line.trim().isEmpty()) {
                continue; // пропускаем пустые строки
            }

            String[] parts = line.split(";");

            // пропускаем заголовок
            if (parts[0].equalsIgnoreCase("city")) {
                continue;
            }

            try {

                String city = parts[0].trim();
                String street = parts[1].trim();
                String house = parts[2].trim();

                String floorStr = parts[3].trim().replace("\"", "");
                int floor = Integer.parseInt(floorStr);

                list.add(new Address(city, street, house, floor));

            } catch (Exception e) {
                System.out.println("Ошибка в строке: " + line);
            }
        }

        reader.close();
        return list;
    }
}
