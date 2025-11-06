import java.util.*;
public class _06_ProductShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input =  scanner.nextLine();

        Map <String, List<String>> storeAndProducts = new TreeMap<>();
        while(!input.equals("Revision")){
            String [] info =input.split(", ");
            if(!storeAndProducts.containsKey(info[0])){
                storeAndProducts.put(info[0], new ArrayList<>());
                storeAndProducts.get(info[0]).add(info[1]);
                storeAndProducts.get(info[0]).add(info[2]);
            } else {
                storeAndProducts.get(info[0]).add(info[1]);
                storeAndProducts.get(info[0]).add(info[2]);
            }
            input = scanner.nextLine();
        }
        for (String store: storeAndProducts.keySet()) {
            System.out.printf("%s->%n", store);
            List <String> products = storeAndProducts.get(store);
            for (int i = 0; i < products.size(); i+=2) {
                double price = Double.parseDouble(products.get(i+1));
                System.out.printf("Product: %s, Price: %.1f%n", products.get(i), price);
            }
        }
    }
}
