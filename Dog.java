package assessment3;

public class Dog extends Pet {
	public Dog(int id, String name, int age, boolean adopted) {
        super(id, name, age, "Dog", adopted);
    }

    public void display() {
        System.out.println(id + " | " + name + " | Dog | Age: " + age + " | Adopted: " + adopted);
    }
}
