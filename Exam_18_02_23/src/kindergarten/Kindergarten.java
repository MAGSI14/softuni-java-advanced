package kindergarten;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class Kindergarten {
    private String name;
    private int capacity;
    private List<Child> registry;

    public Kindergarten(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.registry = new ArrayList<>();
    }
    public boolean addChild(Child child){
        if(this.registry.size() < this.capacity){
            this.registry.add(child);
            return true;
        }
        return false;
    }
    public boolean removeChild(String firstName){
        for(Child child:this.registry){
            if(child.getFirstName().equals(firstName)){
                this.registry.remove(child);
                return true;
            }
        }
        return false;
    }
    public int getChildrenCount(){
        return this.registry.size();
    }
    public Child getChild(String firstName){
        Child ch = null;
        for(Child child:this.registry){
            if(child.getFirstName().equals(firstName)){
                ch = child;
            }
        }
        return ch;
    }
    public String registryReport(){
        StringBuilder sb = new StringBuilder();
            registry.sort(Comparator.comparing(Child::getAge)
                    .thenComparing(Child::getFirstName)
                    .thenComparing(Child::getLastName));
            sb.append(String.format("Registered children in %s:", this.name));
            sb.append(System.lineSeparator());
            for (Child child: registry) {
                sb.append("--").append(System.lineSeparator());
                sb.append(child.toString()).append(System.lineSeparator());
            }
            return sb.toString().trim();
        }
}
