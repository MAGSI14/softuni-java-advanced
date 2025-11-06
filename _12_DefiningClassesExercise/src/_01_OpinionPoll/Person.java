package _01_OpinionPoll;

public class Person {
    private String name;
    private int age;
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public boolean CheckIfAbove30(int age){
        if(age>30){
            return true;
        }
        return false;
    }
    public String toStringPrint(){
        return String.format("%s - %d", this.name, this.age);
    }
}
