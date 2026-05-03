package assessment3;

public class Adopter {
	int petId;
    String name;
    String address;
    String phone;

    public Adopter(int petId, String name, String address, String phone) {
        this.petId = petId;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public void display() {
        System.out.println("Adopter: " + name + ", Address: " + address + ", Phone: " + phone);
    }
}
