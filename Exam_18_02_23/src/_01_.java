import javax.swing.text.html.parser.Entity;
import java.util.*;
public class _01_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] textiles = Arrays.stream(scanner.nextLine().split("\\s+")).
                mapToInt(n -> Integer.parseInt(n))
                .toArray();
        int [] medicaments = Arrays.stream(scanner.nextLine().split("\\s+")).
                mapToInt(n -> Integer.parseInt(n))
                .toArray();
        Deque<Integer> textilesQueue = new ArrayDeque<>();
        Deque<Integer> medicamentsStack = new ArrayDeque<>();
        for (int i = 0; i < textiles.length; i++) {
            textilesQueue.offer(textiles[i]);
        }
        for (int i = 0; i < medicaments.length; i++) {
            medicamentsStack.push(medicaments[i]);
        }
        Map<String, Integer> createdHealingItems = new TreeMap<>();
        while(!textilesQueue.isEmpty() && !medicamentsStack.isEmpty()){
            int healingItem = textilesQueue.peek()+medicamentsStack.peek();
            if(healingItem == 30){
                if(!createdHealingItems.keySet().contains("Patch")){
                    createdHealingItems.put("Patch", 1);
                }else {
                    createdHealingItems.put("Patch", createdHealingItems.get("Patch") + 1);
                }
                textilesQueue.poll();
                medicamentsStack.pop();
            }else if(healingItem == 40){
                if(!createdHealingItems.keySet().contains("Bandage")){
                    createdHealingItems.put("Bandage", 1);
                }else {
                    createdHealingItems.put("Bandage", createdHealingItems.get("Bandage") + 1);
                }
                textilesQueue.poll();
                medicamentsStack.pop();
            }else if (healingItem == 100){
                if(!createdHealingItems.keySet().contains("MedKit")){
                    createdHealingItems.put("MedKit", 1);
                }else {
                    createdHealingItems.put("MedKit", createdHealingItems.get("MedKit") + 1);
                }
                textilesQueue.poll();
                medicamentsStack.pop();
            } else if(healingItem>100){
                if(!createdHealingItems.keySet().contains("MedKit")){
                    createdHealingItems.put("MedKit", 1);
                }else {
                    createdHealingItems.put("MedKit", createdHealingItems.get("MedKit") + 1);
                }
                textilesQueue.poll();
                medicamentsStack.pop();
                healingItem = healingItem - 100 + medicamentsStack.peek();
                medicamentsStack.pop();
                medicamentsStack.push(healingItem);
            } else {
                textilesQueue.poll();
                int med = medicamentsStack.pop() + 10;
                medicamentsStack.push(med);
            }
        }
        if(textilesQueue.isEmpty() && medicamentsStack.isEmpty()){
            System.out.println("Textiles and medicaments are both empty.");
        } else if(medicamentsStack.isEmpty()){
            System.out.println("Medicaments are empty.");
        } else if(textilesQueue.isEmpty()){
            System.out.println("Textiles are empty.");
        }
        List<Map.Entry<String, Integer>> list = new ArrayList<>(createdHealingItems.entrySet());
        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        list.forEach(n -> System.out.println(n.getKey() + " - " + n.getValue()));
        if(!medicamentsStack.isEmpty()){
            List<String> medicament = new ArrayList<>();
            Collections.addAll(medicament, medicamentsStack.toString());
            String format = String.join(", ", medicament);
            format = format.replaceAll("[\\[\\]]", "");
            System.out.printf("Medicaments left: %s%n", format);
        } else if (!textilesQueue.isEmpty()) {
            List<String> textile = new ArrayList<>();
            Collections.addAll(textile, textilesQueue.toString());
            String format = String.join(", ", textile);
            format = format.replaceAll("[\\[\\]]", "");
            System.out.printf("Textiles left: %s%n", format);
        }
    }
}