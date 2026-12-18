package Bai1;

public class b1 {
    public int tinhdien(int kwh){
        if(kwh<0){
            throw new IllegalArgumentException("so kwh ko duoc nho hon 0");
        }
        if(kwh<=50){
            return 1800;
        }
        if(kwh<=100){
            return 2000;
        }
        return 2500;
    }
}
