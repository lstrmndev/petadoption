package assessment3;

public class Cat extends Pet {
	public Cat(int id, String name, int age, boolean adopted) {
        super(id, name, age, "Cat", adopted);
    }

    public void display() {
        System.out.println(id + " | " + name + " | Cat | Age: " + age + " | Adopted: " + adopted);
    }
}
