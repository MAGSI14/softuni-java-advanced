package _03_ElephantSanctuary;

import java.util.ArrayList;
import java.util.List;

public class Habitat {
    private List<Elephant> data;
    private int capacity;

    public Habitat( int capacity) {
        this.data = new ArrayList<>();
        this.capacity = capacity;
    }
    public void add(Elephant elephant){
        if(this.data.size()<this.capacity){
            this.data.add(elephant);
        }
    }
    public boolean remove(String name){
        for(Elephant elephant:data){
            if(elephant.getName().equals(name)){
                data.remove(elephant);
                return true;
            }
        }
        return false;
    }
    public Elephant getElephant(String retiredFrom){
        Elephant elephant = null;
        for (Elephant el:data) {
            if(el.getRetiredFrom().equals(retiredFrom)){
                elephant = el;
            }
        }
        return elephant;
    }
    public Elephant getOldestElephant(){
        Elephant elephant = null;
        int age = 0;
        for (Elephant e:data) {
            if(e.getAge()>age){
                age = e.getAge();
            }
        }
        for (Elephant el:data) {
            if(el.getAge() == age){
                elephant = el;
            }
        }
        return elephant;

    }
    public int getAllElephants() {
        return data.size();
    }
    public String getReport(){
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Saved elephants in the park: "));
        sb.append(System.lineSeparator());
        for (Elephant elephant:data) {
            sb.append(String.format("%s came from: %s",elephant.getName(), elephant.getRetiredFrom()));
            sb.append(System.lineSeparator());
        }
        return sb.toString().trim();
    }
}
