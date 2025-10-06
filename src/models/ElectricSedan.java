package models;
import interfaces.ElectroSedanable;
public class ElectricSedan extends ElectroCar implements ElectroSedanable {
    public ElectricSedan(int year, int horsePower, String brand, int batteryCapacity, boolean move, int idx) {
        super(year, horsePower, brand,batteryCapacity,move, idx );
    }
    @Override
    public void loser(){
        System.out.println("Курить плохо " + smoke);
    }
}
