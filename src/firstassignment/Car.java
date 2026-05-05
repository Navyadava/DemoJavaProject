package firstassignment;
public class Car 
{
    String brand;
    String model;
    int year;

    public void displayDetails() 
    {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println();
    }

    public static void main(String[] args) 
    {

        Car car = new Car();
        car.brand = "Toyota";
        car.model = "Camry";
        car.year = 2022;

        car.displayDetails();
    }    
}