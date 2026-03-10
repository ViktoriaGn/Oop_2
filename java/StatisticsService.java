import java.util.*;

public class StatisticsService {

    public static void findDuplicates(List<Address> list) {

        Map<Address, Integer> map = new HashMap<>();

        for (Address address : list) {
            map.put(address, map.getOrDefault(address, 0) + 1);
        }

        System.out.println("Дубликаты:");

        for (Map.Entry<Address, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

    public static void floorStatistics(List<Address> list) {

        Map<String, int[]> stats = new HashMap<>();

        for (Address address : list) {

            stats.putIfAbsent(address.getCity(), new int[5]);

            int floor = address.getFloor();

            if (floor >= 1 && floor <= 5) {
                stats.get(address.getCity())[floor - 1]++;
            }
        }

        System.out.println("Статистика этажности:");

        for (String city : stats.keySet()) {

            System.out.println(city + ":");

            int[] floors = stats.get(city);

            for (int i = 0; i < floors.length; i++) {
                System.out.println((i + 1) + " этажей: " + floors[i]);
            }
        }
    }
}