package _03_SoftUniStudents;

import java.util.ArrayList;
import java.util.List;

public class SoftUni {
    private int capacity;
    private List<Student> data;
    public SoftUni(int capacity){
        this.capacity = capacity;
        this.data = new ArrayList<>();
    }

    public int getCapacity() {
        return capacity;
    }
    public int getCount(){
        return this.data.size();
    }
    public String insert(Student student){
        if(this.data.size()<getCapacity()){
            this.data.add(student);
            return String.format("Added student %s %s", student.getFirstName(), student.getLastName());
        } else if(this.data.contains(student)){
            return "Student is already in the hall.";
        }else if (this.data.size() == this.capacity){
            return "The hall is full.";
        }
        return "";
    }
    public String remove(Student student){
        if(this.data.contains(student)){
            this.data.remove(student);
            return String.format("Removed student %s %s", student.getFirstName(), student.getLastName());
        } else {
            return "Student not found.";
        }
    }
    public Student getStudent(String firstName, String lastName) {
        for (Student student : this.data){
            if(student.getFirstName().equals(firstName) && student.getLastName().equals(lastName)) {
                return student;
            }
        }
        return null;
    }
    public String getStatistics(){
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Hall size: %d%n", getCount()));
        this.data.forEach(n -> sb.append(n.toString()).append(System.lineSeparator()));
        return sb.toString();
    }
}
