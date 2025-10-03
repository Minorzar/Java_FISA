package TD2_2D;

import java.util.ArrayList;

public class Vehicle {

    private String model;
    private Double speed;
    private final Double maxSpeed;
    private int indexInList;
    private static ArrayList<Vehicle> listOfVehicles = new ArrayList<>();

    private static int nbVehicles = 0;

    public Vehicle(String model, Double maxSpeed) {
        this.maxSpeed = maxSpeed;
        this.speed = 0.0;
        this.model = model;

        listOfVehicles.add(this);
        this.indexInList = listOfVehicles.indexOf(this);

        nbVehicles++;
    }

    public Vehicle(String model, Double maxSpeed, int indexInList) {
        this.maxSpeed = maxSpeed;
        this.speed = 0.0;
        this.model = model;

        listOfVehicles.add(indexInList, this);
        this.indexInList = indexInList;

        nbVehicles++;
    }

    public void accelerate(double acceleration) {
        speed = (speed + acceleration > maxSpeed) ? maxSpeed : (speed + acceleration);
    }

    @Override
    public String toString() {
        return "Vehicle : " + model + " going at " + speed + "km/h over max speed of " + maxSpeed + "km/h.";
    }

    public void removeFromList() {
        listOfVehicles.remove(indexInList);
    }

    public static ArrayList<Vehicle> getListOfVehicles() {
        return listOfVehicles;
    }

    public static int getNbVehicles() {
        return nbVehicles;
    }

    public static Vehicle getFastestVehicle() {
        if (listOfVehicles.isEmpty()) {
            return null;
        }

        Vehicle fastest = listOfVehicles.getFirst();
        for (Vehicle v : listOfVehicles) {
            if (v.speed > fastest.speed) {
                fastest = v;
            }
        }
        return fastest;
    }

    @Override
    protected void finalize() throws Throwable {
        try {
            nbVehicles--;
            System.out.println("Vehicle détruit : " + model + ". Nb véhicules restants = " + nbVehicles);
        } finally {
            super.finalize();
        }
    }
}
