public class Passenger {

    String name;
    int age;
    String phone;

    public Passenger(String name, int age, String phone) {
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public void displayPassenger() {
        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
    }
}