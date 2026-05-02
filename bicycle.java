package test;

import java.util.Scanner;

class Bicycle {        
    public int cadence, gear, speed;
    String owner, type;

    public Bicycle(int startCadence, int startSpeed, int startGear, String startType, String startOwner) {
        this.gear = startGear;
        this.cadence = startCadence;
        this.speed = startSpeed;
        this.type = startType;
        this.owner = startOwner;
    }

    public String getInfo (){
        String message;
        message = this.owner + " owns this " + this.type + " bicycle.";
        message += "\nCurrently we are in gear "+ this.gear + " and going " + this.speed + " MPH.";
        message += "\nThe cadence is " + this.cadence + " RPM.";
        return message;
    }
}

public class Im {
    static Scanner userinput = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter your name: ");
        String owner = userinput.nextLine();

        System.out.print("Enter bicycle type: ");
        String type = userinput.nextLine();

        System.out.print("Enter cadence (RPM): ");
        int cadence = userinput.nextInt();

        System.out.print("Enter speed (MPH): ");
        int speed = userinput.nextInt();

        System.out.print("Enter gear: ");
        int gear = userinput.nextInt();
        
        
        Bicycle myBike = new Bicycle(cadence, speed, gear, type, owner);

        System.out.println("\n--- Bike Info ---");
        System.out.println(myBike.getInfo());

        System.out.println("\n--- Suggestions ---");

        if (speed < 10) {
            System.out.println("Try increasing your speed for a better workout.");
        } else if (speed <= 20) {
            System.out.println("You are at a good steady pace.");
        } else {
            System.out.println("Fast riding! Great cardio.");
        }

        if (cadence < 50) {
            System.out.println("Increase your cadence.");
        } else if (cadence <= 90) {
            System.out.println("Good cadence range.");
        } else {
            System.out.println("Very high cadence—be careful!");
        }

        System.out.print("\nHow many minutes will you ride? ");
        int minutes = userinput.nextInt();

        int distance = speed * minutes / 60;
        System.out.println("Estimated distance: " + distance + " miles.");

        if (minutes < 20) {
            System.out.println("Short ride planned.");
        } else if (minutes <= 45) {
            System.out.println("Nice medium workout.");
        } else {
            System.out.println("Long endurance ride—great job!");
        }

        System.out.println("\nGood luck, " + owner + "!");
    }
}
