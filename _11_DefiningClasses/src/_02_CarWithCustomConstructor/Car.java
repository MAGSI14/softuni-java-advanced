package _02_CarWithCustomConstructor;

public class Car {
    private String brand;
    private String model;
    private int HP;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }
    public String carInfo(){
        return String.format("The car is: %s %s - %d HP.", this.brand, this.model, this.HP);
    }
    public Car(String brand, String model, int HP){
        this(brand);
        this.model = model;
        this.HP = HP;
    }
    public Car(String brand){
        this.brand = brand;
        this.model = "unknown";
        this.HP = -1;
    }
}
