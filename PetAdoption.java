package assessment3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class PetAdoption {
    static ArrayList<Pet> pets = new ArrayList<>();
    static ArrayList<Adopter> adopters = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();
        loadAdopters();

        boolean running = true;

        while (running) {
            System.out.println("\n--- PET ADOPTION SYSTEM ---");
            System.out.println("1. Add Pet");
            System.out.println("2. View Pets");
            System.out.println("3. Search Pet");
            System.out.println("4. Update Pet");
            System.out.println("5. Delete Pet");
            System.out.println("6. Adopt Pet");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addPet();
                    break;
                case 2:
                    viewPets();
                    break;
                case 3:
                    searchPet();
                    break;
                case 4:
                    updatePet();
                    break;
                case 5:
                    deletePet();
                    break;
                case 6:
                    adoptPet();
                    break;
                case 7:
                    saveToFile();
                    saveAdopters();
                    System.out.println("Data saved. Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        }
    }

    static void addPet() {
        try {
            int id = pets.size() + 1;

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Type (Dog/Cat): ");
            String type = sc.nextLine();

            Pet p;
            if (type.equalsIgnoreCase("Dog")) {
                p = new Dog(id, name, age, false);
            } else if (type.equalsIgnoreCase("Cat")) {
                p = new Cat(id, name, age, false);
            } else {
                System.out.println("Invalid type of pet! Returning to main menu.");
                return;
            }

            pets.add(p);
            saveToFile();

            System.out.println("Pet Added Successfully! ID = " + id);

        } catch (Exception e) {
            System.out.println("Invalid input! Returning to main menu.");
        }
    }

    static void viewPets() {
        for (Pet p : pets) {
            p.display();
        }
    }

    static void searchPet() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Pet p : pets) {
                if (p.getId() == id) {
                    p.display();

                    if (p.isAdopted()) {
                        for (Adopter a : adopters) {
                            if (a.petId == id) {
                                a.display();
                            }
                        }
                    } else {
                        System.out.println("Not adopted yet.");
                    }
                    return;
                }
            }
            System.out.println("Not found!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }

    static void updatePet() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Pet p : pets) {
                if (p.getId() == id) {
                    System.out.print("New Name: ");
                    String name = sc.nextLine();
                    p.setName(name);

                    saveToFile();
                    System.out.println("Updated!");
                    return;
                }
            }
            System.out.println("Not found!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }

    static void deletePet() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            pets.removeIf(p -> p.getId() == id);
            saveToFile();

            System.out.println("Deleted!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }

    static void adoptPet() {
        try {
            System.out.print("Enter Pet ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Pet p : pets) {
                if (p.getId() == id && !p.isAdopted()) {

                    System.out.print("Adopter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    p.setAdopted(true);

                    Adopter adopter = new Adopter(id, name, address, phone);
                    adopters.add(adopter);

                    saveToFile();
                    saveAdopters();

                    System.out.println("Pet Adopted Successfully!");
                    return;
                }
            }
            System.out.println("Pet not found or already adopted!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }

    static void saveToFile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("pets.txt"));
            for (Pet p : pets) {
                bw.write(p.id + "," + p.name + "," + p.age + "," + p.type + "," + p.adopted);
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving pets file!");
        }
    }

    static void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("pets.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");

                int id = Integer.parseInt(d[0]);
                String name = d[1];
                int age = Integer.parseInt(d[2]);
                String type = d[3];
                boolean adopted = Boolean.parseBoolean(d[4]);

                Pet p;
                if (type.equalsIgnoreCase("Dog"))
                    p = new Dog(id, name, age, adopted);
                else
                    p = new Cat(id, name, age, adopted);

                pets.add(p);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No pet file found.");
        }
    }

    static void saveAdopters() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("adopters.txt"));
            for (Adopter a : adopters) {
                bw.write(a.petId + "," + a.name + "," + a.address + "," + a.phone);
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving adopters!");
        }
    }

    static void loadAdopters() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("adopters.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                adopters.add(new Adopter(
                        Integer.parseInt(d[0]), d[1], d[2], d[3]));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No adopter file found.");
        }
    }

}
