import java.util.*;

class vehicle
{
    Scanner sc = new Scanner(System.in);

    double speed = sc.nextDouble();
    double fuelCapacity = sc.nextDouble();
}

class car extends vehicle
{
    void calculateTravelDistance()
    {
        double travelDistance = speed * fuelCapacity;
        travelDistance = Math.round(travelDistance * 100.0) / 100.0;
        System.out.println("Speed: " + speed + " km/hr");
        System.out.println("Fuel Capacity: " + fuelCapacity + " liters");
        System.out.println("Travel Distance: " + travelDistance + " km");
    }

    public static void main(String[] args)
    {
        car c1 = new car();
        c1.calculateTravelDistance();
    }
}


