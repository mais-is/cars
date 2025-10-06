package models;
import interfaces.Truckable;
public class Truck extends Car implements Truckable {
    int loadCapacity;
    int maxCapacity;
    public Truck(int year, int horsePower, String brand, int loadCapacity,boolean move, int idx) {
        super(year, horsePower, brand, move, idx);
            this.loadCapacity = loadCapacity;
    }
    @Override
    public void drive(){
        System.out.println(brand);
}
    @Override
    public void stop() {System.out.println(brand+" остановка");}

    @Override
    public void ultra(){
        System.out.println("i have nothing to say " + idk);
    }
    public void setLoadCapacity(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

}


