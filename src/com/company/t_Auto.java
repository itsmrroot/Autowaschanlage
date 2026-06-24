package com.company;

public class t_Auto {

    private String carColor;
    private String  carType;
    private String carLicenses;

    public t_Auto() {};

    public t_Auto(String carColor, String carType, String carLicenses) {
        this.carColor = carColor;
        this.carType = carType;
        this.carLicenses = carLicenses;
    }

    public String getCarColor() {return carColor;}

    public void setCarColor(String carColor) {this.carColor = carColor;}

    public String getCarType() {return carType;}

    public void setCarType(String carType) {this.carType = carType;}

    public String getCarLicenses() {return carLicenses;}

    public void setCarLicenses(String carLicenses) {this.carLicenses = carLicenses;}

    public void printAuto(){
        String line  = "-".repeat(35);
        String line2 = "─".repeat(35);

        System.out.println();
        System.out.println(line);
        System.out.println("------------Waschanlage-----------");
        System.out.println(carColor + " " + carType + " " + carLicenses);
        System.out.println(line);
        System.out.println(line2);
        System.out.println();
    }

    @Override
    public String toString() {
        return String.format(
                "%-15s %-15s  Kennzeichen.: %-12s  |",
                carType, carColor, carLicenses
        );}
}
