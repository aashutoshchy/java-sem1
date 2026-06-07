package Workshop;
import java.util.*;

public class CountryCapitalMap {

    public static void printMap(HashMap<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static String getCapital(HashMap<String, String> map, String country) {
        return map.get(country);
    }

    public static boolean containsCapital(HashMap<String, String> map, String capital) {
        return map.containsValue(capital);
    }

    public static void main(String[] args) {
        HashMap<String, String> countryCapitals = new HashMap<>();

        countryCapitals.put("Nepal", "Kathmandu");
        countryCapitals.put("South Korea", "Seoul");
        countryCapitals.put("USA", "Washington D.C.");
        countryCapitals.put("Japan", "Tokyo");
        countryCapitals.put("UK", "London");

        printMap(countryCapitals);

        System.out.println("Capital of Nepal: " + getCapital(countryCapitals, "Nepal"));

        System.out.println("Contains 'Seoul': " + containsCapital(countryCapitals, "Seoul"));

        for (String country : countryCapitals.keySet()) {
            System.out.println(country + " : " + countryCapitals.get(country));
        }
    }
}