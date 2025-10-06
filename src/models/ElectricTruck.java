package models;
import interfaces.ElectricTruckable;
public class ElectricTruck extends ElectroCar implements ElectricTruckable {
    int loadCapacity;
    int maxCapacity;
    int nowater;
    public ElectricTruck(int year, int horsePower, String brand, int batteryCapacity, boolean move, int idx, int nowater) {
        super(year, horsePower, brand,batteryCapacity ,move, idx);
        System.out.println("загрузка на"+loadCapacity);
    }
    @Override
    public void potato(){
        if (water > nowater){
            System.out.println("у тебя вырастит картошка");
        } else {
            System.out.println("Не судьба");
        }
        }
    }

