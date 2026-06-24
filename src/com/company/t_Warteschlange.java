package com.company;

import java.util.List;

public class t_Warteschlange extends Thread {

    private final List<t_Auto> myWashList;

    public t_Warteschlange(List<t_Auto> washList) {
        this.myWashList = washList;
    }

    @Override
    public void run() {
        System.out.println("\nWaschanlage läuft...");
        try {
            while (!Thread.currentThread().isInterrupted()) {
                if (!myWashList.isEmpty()) {
                    t_Auto car = myWashList.get(0);
                    System.out.printf("%nWasche Auto: %s %s (Kennzeichen: %s)...%n",
                            car.getCarColor(), car.getCarType(), car.getCarLicenses());
                    Thread.sleep(4000);
                    myWashList.remove(0);
                    System.out.printf("Fertig! Noch %d Auto(s) in der Warteschlange.%n", myWashList.size());
                } else {

                    Thread.sleep(1000);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("\nWaschvorgang gestoppt.");
    }
}