class Car {
    String model;
    String company;
    double price;
    String color;

    // Constructor
    Car(String model, String company, double price, String color) {
        this.model = model;
        this.company = company;
        this.price = price;
        this.color = color;
    }

    // Method to display car details
    void display() {
        System.out.println("Model: " + model);
        System.out.println("Company: " + company);
        System.out.println("Price: ₹" + price);
        System.out.println("Color: " + color);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        // Creating Car objects
        Car c1 = new Car("Swift", "Maruti Suzuki", 700000, "White");
        Car c2 = new Car("i20", "Hyundai", 900000, "Red");

        // Displaying information
        c1.display();
        c2.display();
    }
}
