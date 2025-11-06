import java.util.*;
public class _07_CitiesByContinentAndCountry {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Map<String, Map<String, String>> continentCountryCity = new LinkedHashMap<>();
        Map <String, String> countryCity = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            String [] info = scanner.nextLine().split("\\s+");
            if(!continentCountryCity.containsKey(info[0])){
                continentCountryCity.put(info[0], new HashMap<>());
                continentCountryCity.get(info[0]).put(info[1],countryCity.get(info[1]));
            } else{
                continentCountryCity.get(info[0]).put(info[1],countryCity.get(info[1]));
            }
            if(!countryCity.containsKey(info[1])){
                countryCity.put(info[1], info[2]);
            } else {
                countryCity.put(info[1], countryCity.get(info[1]) + ", " + info[2]);
            }
        }
        for (String continent: continentCountryCity.keySet()) {
            System.out.printf("%s:%n", continent);
            String currentCountry = continentCountryCity.get(continent).toString();
            if(continentCountryCity.containsValue(currentCountry)) {
                for (String country : countryCity.keySet()) {
                    System.out.println(country + " -> " + countryCity.get(country));
                }
            }
        }
    }
}
