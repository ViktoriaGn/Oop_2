import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("Введите путь к файлу или exit:");

            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {

                long start = System.currentTimeMillis();

                List<Address> list;

                if (input.endsWith(".csv")) {

                    list = CSVReader.readCSV(input);

                } else if (input.endsWith(".xml")) {

                    list = XMLReader.readXML(input);

                } else {

                    System.out.println("Неверный формат файла");
                    continue;
                }

                StatisticsService.findDuplicates(list);

                StatisticsService.floorStatistics(list);

                long end = System.currentTimeMillis();

                System.out.println("Время обработки: " + (end - start) + " ms");

            } catch (Exception e) {

                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        scanner.close();
    }
}

