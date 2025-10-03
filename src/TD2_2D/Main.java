package TD2_2D;

import java.util.ArrayList;

public class Main {

    static void main(String[] argv) {

        // Exercise 0
        /*
        Vehicle vehicle1 = new Vehicle("Tesla", 300.0);
        Vehicle vehicle2 = new Vehicle("Twingo", 250.0);

        System.out.println(vehicle1);
        System.out.println(vehicle2);
         */

        // Exercise 1
        /*
        ArrayList<Vehicle> vehicles = new ArrayList<>(5);
        vehicles.add(new Vehicle("Fusée spatiale", 30000.0));
        vehicles.add(new Vehicle("Voiture", 130.0));
        vehicles.add(new Vehicle("Trottinette", 8.0));
        vehicles.add(new Vehicle("Scooter", 60.0));
        vehicles.add(new Vehicle("TGV", 300.0));

        vehicles.forEach(System.out::println); // Va utiliser println sur tout les éléments de la liste
        //vehicles.forEach(vehicle -> System.out.println(vehicle)); // Même chose avec une fonction lambda. Moins élégant.

        System.out.println();

        vehicles.forEach(vehicle -> vehicle.accelerate(10.0)); // Parcours la liste et fait accélérer tout les véhicules de 10.
        vehicles.forEach(System.out::println);

        System.out.println();

        vehicles.remove(2) ; // La liste commence à 0, le 3ème éléments est donc 2.
        vehicles.forEach(System.out::println);

        System.out.println();

        vehicles.add(2, new Vehicle("Pompier", 150.0));
        vehicles.forEach(System.out::println);
        */

        // Exercise 2
        /*
        new Vehicle("Fusée spatiale", 30000.0);
        new Vehicle("Voiture", 130.0);
        new Vehicle("Trottinette", 8.0);
        new Vehicle("Scooter", 60.0);
        new Vehicle("TGV", 300.0);

        Vehicle.getListOfVehicles().forEach(System.out::println);

        System.out.println();

        Vehicle.getListOfVehicles().forEach(v -> v.accelerate(10));
        Vehicle.getListOfVehicles().forEach(System.out::println);

        System.out.println();

        Vehicle.getListOfVehicles().remove(2);
        Vehicle.getListOfVehicles().forEach(System.out::println);

        System.out.println();

        new Vehicle("Pompier", 150.0, 2);
        Vehicle.getListOfVehicles().forEach(System.out::println);

        System.out.println();

        Vehicle v = Vehicle.getListOfVehicles().getFirst();
        v.removeFromList();
        Vehicle.getListOfVehicles().forEach(System.out::println);
         */

        // Exercise 3
        /*
        Vehicle v1 = new Vehicle("Fusée spatiale", 30000.0);
        Vehicle v2 = new Vehicle("Voiture", 130.0);
        Vehicle v3 = new Vehicle("Trottinette", 8.0);
        Vehicle v4 = new Vehicle("Scooter", 60.0);
        Vehicle v5 = new Vehicle("TGV", 300.0);

        System.out.println("Nb véhicules = " + Vehicle.getNbVehicles());

        v2 = null;
        System.gc();

        System.out.println("Nb véhicules après GC = " + Vehicle.getNbVehicles()); // Restera 5 à cause de deprecated de finalyse.
         */

        // Exercise 4

        Vehicle v1 = new Vehicle("Fusée spatiale", 30000.0);
        Vehicle v2 = new Vehicle("Voiture", 130.0);
        Vehicle v3 = new Vehicle("Trottinette", 8.0);
        Vehicle v4 = new Vehicle("Scooter", 60.0);
        Vehicle v5 = new Vehicle("TGV", 300.0);

        v1.accelerate(80.0);
        v2.accelerate(90.0);
        v3.accelerate(150.0);
        v4.accelerate(60.0);
        v5.accelerate(280.0);

        Vehicle fastest = Vehicle.getFastestVehicle();
        System.out.println("Fastest vehicle is : " + fastest);

    }

}
