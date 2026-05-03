package assessment3;

public abstract class Pet {
	protected int id;
    protected String name;
    protected int age;
    protected String type;
    protected boolean adopted;

    public Pet(int id, String name, int age, String type, boolean adopted) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.type = type;
        this.adopted = adopted;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    
    public boolean isAdopted() {
        return adopted;
    }

    public abstract void display();
}
