import java.util.*;

abstract class Vehicle{
    private final String NumberPlate;
    
    public Vehicle(String numberPlate){
        this.NumberPlate=numberPlate;
    }

    public String getNumberPlate(){
        return NumberPlate;
    }

    //abstract method to be implemented by subclasses
    protected abstract double getHourlyRate();

    //contract method to calculate parking fee based on hours parked
    public double calculateParkingFee(int hours){
        return getHourlyRate()*hours;
    }
}

class Bike extends Vehicle{
    public Bike(String numberPlate){
        super(numberPlate);
    }

    @Override 
    protected double getHourlyRate(){
        return 10.0; // hourly rate for bike
    }
}

class Car extends Vehicle{
    public Car(String numberPlate){
        super(numberPlate);
    }

    @Override 
    protected double getHourlyRate(){
        return 30.0; // hourly rate for car
    }
}

class Truck extends Vehicle{
    public Truck(String numberPlate){
        super(numberPlate);
    }

    @Override 
    protected double getHourlyRate(){
        return 50.0; // hourly rate for truck
    }
}

// --Payment Strategy Interface
interface PaymentMethod{
    void pay(double amount);
}

class UpiPayment implements PaymentMethod{
    private final String upiId;
    
    public UpiPayment(String upiId){
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount){
        System.out.println("Paid $ " + amount + " via UPI ( "+upiId+" )");
    }
}

class CashPayment implements PaymentMethod{
    private final String amount;
    public CashPayment(String amount){
        this.amount=amount;
    }

    @Override
    public void pay(double amount){
        System.out.println("Paid $ " + amount + " in cash ");
    }
}

class ParkingLot{
    private final List<Vehicle> parkedVehicles=new ArrayList<>();
    private static int totalVehicles=0;

    public void enterVehicle(Vehicle vehicle){
        parkedVehicles.add(vehicle);
        totalVehicles++;
        System.out.println(vehicle.getNumberPlate()+" entered");
    }

    public void exitVehicle(Vehicle vehicle,int hourparked,PaymentMethod paymentmethod){
        if(!parkedVehicles.contains(vehicle)){
            throw new IllegalStateException("Vehicle not found in the parking lot");
        }
        
        double fee=vehicle.calculateParkingFee(hourparked);
        paymentmethod.pay(fee);
        parkedVehicles.remove(vehicle);
        totalVehicles--;
        System.out.println(vehicle.getNumberPlate()+" exited");
    }   

    public void showParked(){
        System.out.println("Currently parked vehicles: "+totalVehicles);
        for(Vehicle vehicle: parkedVehicles){
            System.out.println("- " + vehicle.getNumberPlate());
        }
    }
}
public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();

        Vehicle bike=new Bike("BIKE-123");
        Vehicle car=new Car("CAR-456");
        Vehicle truck=new Truck("TRUCK-789");

        lot.enterVehicle(bike);
        lot.enterVehicle(car);  
        lot.enterVehicle(truck);

        lot.showParked();

        lot.exitVehicle(bike,2,new UpiPayment("ani@okicici"));
        lot.showParked();
    }
}
