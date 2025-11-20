import java.util.HashMap;
import java.util.Map;

 class Overide {


    public interface Borrowable {
        void borrow();
        void returnBook();
        boolean isBorrowed();
    }

    public static abstract class Book {
        protected String title;
        protected String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }
        public abstract void displayInfo();
    }

    public static class PrintedBook extends Book implements Borrowable {
        private boolean isBorrowed = false;

        public PrintedBook(String title, String author) {
            super(title, author);
        }

        @Override
        public void displayInfo() {
            System.out.println("   [PrintedBook] " + title + ", Author: " + author + ", Borrowed: " + isBorrowed);
        }

        @Override
        public void borrow() { this.isBorrowed = true; }
        @Override
        public void returnBook() { this.isBorrowed = false; }
        @Override
        public boolean isBorrowed() { return isBorrowed; }
    }

    public static class EBook extends Book {
        public EBook(String title, String author) { super(title, author); }

        @Override
        public void displayInfo() {
            System.out.println("   [EBook] " + title + ", Author: " + author + " (Digital)");
        }
    }


    public interface Discountable {
        void applyDiscount(double percent);
    }

    public static abstract class Product {
        private String name; // Інкапсуляція
        protected double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        // ВИПРАВЛЕНО: Додано метод getName()
        public String getName() { return name; }

        public double getPrice() { return price; }

        public abstract void displayDetails();
    }

    public static class Clothes extends Product implements Discountable {
        public Clothes(String name, double price) { super(name, price); }

        @Override
        public void displayDetails() {
            System.out.printf("   [Clothes] %s, Price: %.2f%n", getName(), getPrice());
        }

        @Override
        public void applyDiscount(double percent) {
            this.price *= (1 - percent / 100.0);
        }
    }


    public interface Transactionable {
        void deposit(double amount);
        boolean withdraw(double amount);
    }

    public static class BankAccount implements Transactionable {
        private double balance;

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        public double getBalance() { return balance; }

        @Override
        public void deposit(double amount) {
            if (amount > 0) balance += amount;
        }

        @Override
        public boolean withdraw(double amount) {
            if (amount > 0 && balance >= amount) {
                balance -= amount;
                return true;
            }
            return false;
        }
    }

    public static class SavingsAccount extends BankAccount {
        private final double MIN_BALANCE = 100.0;

        public SavingsAccount(double initialBalance) {
            super(initialBalance);
        }

        @Override
        public boolean withdraw(double amount) {
            if (getBalance() - amount < MIN_BALANCE) {
                return false;
            }
            return super.withdraw(amount);
        }
    }


    public interface Feedable {
        void feed();
    }

    public static abstract class Animal {
        protected String name;

        public Animal(String name) { this.name = name; }
        public abstract void makeSound();
    }

    public static class Lion extends Animal implements Feedable {
        public Lion(String name) { super(name); }

        @Override
        public void makeSound() { System.out.println("   Lion " + name + " roars!"); }

        @Override
        public void feed() { System.out.println("   Lion " + name + " eats meat."); }
    }


    public interface Evaluable {
        void setGrade(String subject, int grade);
    }

    public static abstract class Person {
        protected String name;

        public Person(String name) { this.name = name; }
        public abstract void introduce();
    }

    public static class Student extends Person implements Evaluable {
        private Map<String, Integer> grades = new HashMap<>();

        public Student(String name) { super(name); }

        @Override
        public void introduce() { System.out.println("   Student: " + name); }

        @Override
        public void setGrade(String subject, int grade) {
            if (grade >= 1 && grade <= 12) grades.put(subject, grade);
        }
        public int getGrade(String subject) { return grades.getOrDefault(subject, 0); }
    }


    public interface Loadable {
        void loadCargo(double weight);
    }

    public static abstract class Vehicle {
        protected String model;
        protected double maxLoad;

        public Vehicle(String model, double maxLoad) {
            this.model = model;
            this.maxLoad = maxLoad;
        }
        public abstract void move();
    }

    public static class Truck extends Vehicle implements Loadable {
        private double currentLoad = 0;

        public Truck(String model, double maxLoad) { super(model, maxLoad); }

        @Override
        public void move() { System.out.println("   Truck " + model + " is moving cargo."); }

        @Override
        public void loadCargo(double weight) {
            if (currentLoad + weight <= maxLoad) {
                currentLoad += weight;
                System.out.println("   Truck " + model + " loaded: " + currentLoad);
            }
        }
    }


    public interface Promotable {
        void promote();
    }

    public static class Employee {
        protected String name;
        protected double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public double getSalary() { return salary; }
        public void setSalary(double salary) { this.salary = salary; }

        public void work() {
            System.out.println("   Employee " + name + " performs general tasks.");
        }
    }

    public static class Manager extends Employee implements Promotable {
        public Manager(String name, double salary) { super(name, salary); }

        @Override
        public void work() {
            System.out.println("   Manager " + name + " is managing the team.");
        }

        @Override
        public void promote() {
            setSalary(getSalary() * 1.15);
            System.out.printf("   Manager %s promoted. New Salary: %.2f%n", name, getSalary());
        }
    }


    public interface Playable {
        void play();
    }

    public static abstract class Track implements Playable {
        protected String title;

        public Track(String title) { this.title = title; }
    }

    public static class MP3Track extends Track {
        public MP3Track(String title) { super(title); }

        @Override
        public void play() {
            System.out.println("   Playing MP3: " + title);
        }
    }


    public interface Storable {
        void saveToDatabase();
    }

    public static abstract class MedicalRecord {
        protected String recordId;

        public MedicalRecord(String recordId) { this.recordId = recordId; }
        public abstract void displayConfidentialInfo();
    }

    public static class PatientRecord extends MedicalRecord implements Storable {
        private String patientName;

        public PatientRecord(String recordId, String patientName) {
            super(recordId);
            this.patientName = patientName;
        }

        @Override
        public void displayConfidentialInfo() {
            System.out.println("   Patient Record ID: " + recordId + ", Name: " + patientName);
        }

        @Override
        public void saveToDatabase() {
            System.out.println("   Saving Patient " + patientName + " data.");
        }
    }


    public interface Levelable {
        void levelUp();
    }

    public static abstract class Character {
        protected String name;
        protected int health;

        public Character(String name, int health) {
            this.name = name;
            this.health = health;
        }

        public int getHealth() { return health; }
        public abstract void attack(Character target);
        public abstract void defend();
    }

    public static class Warrior extends Character implements Levelable {
        public Warrior(String name, int health) { super(name, health); }

        @Override
        public void attack(Character target) {
            int damage = 20;
            System.out.println("   Warrior " + name + " attacks " + target.name + " for " + damage + " damage.");
            target.health -= damage;
        }

        @Override
        public void defend() { System.out.println("   Warrior " + name + " defends."); }

        @Override
        public void levelUp() {
            this.health += 10;
            System.out.println("   Warrior " + name + " leveled up!");
        }
    }

    // ВИПРАВЛЕНО: Додано відсутній клас Mage
    public static class Mage extends Character {
        public Mage(String name, int health) {
            super(name, health);
        }

        @Override
        public void attack(Character target) {
            int damage = 35;
            System.out.println("   Mage " + name + " casts a spell on " + target.name + " for " + damage + " damage.");
            target.health -= damage;
        }

        @Override
        public void defend() {
            System.out.println("   Mage " + name + " casts a barrier.");
        }
    }



    public static void main(String[] args) {



        System.out.println("1. БІБЛІОТЕКА");
        Book b1 = new PrintedBook("1984", "Orwell");
        ((PrintedBook) b1).borrow();
        b1.displayInfo();


        System.out.println("\n2. ІНТЕРНЕТ-МАГАЗИН");
        Product p1 = new Clothes("T-Shirt", 500.0);
        ((Discountable) p1).applyDiscount(20.0);
        p1.displayDetails();


        System.out.println("\n3. БАНКІВСЬКА СИСТЕМА");
        BankAccount acc1 = new SavingsAccount(150.0);
        acc1.withdraw(60.0);
        System.out.println("   Balance: " + acc1.getBalance());


        System.out.println("\n4. ЗООПАРК");
        Animal a1 = new Lion("Leo");
        a1.makeSound();
        ((Feedable) a1).feed();


        System.out.println("\n5. ОСВІТНЯ СИСТЕМА");
        Student s1 = new Student("Alex");
        s1.setGrade("Math", 10);
        System.out.println("   Alex's Grade: " + s1.getGrade("Math"));


        System.out.println("\n6. ТРАНСПОРТНА КОМПАНІЯ");
        Truck t1 = new Truck("MAN", 20.0);
        t1.loadCargo(5.0);
        t1.move();


        System.out.println("\n7. СИСТЕМА УПРАВЛІННЯ ПЕРСОНАЛОМ");
        Manager m1 = new Manager("Ivan", 50000.0);
        m1.work();
        m1.promote();


        System.out.println("\n8. МУЗИЧНИЙ ПЛЕЄР");
        Playable track = new MP3Track("Best Song Ever");
        track.play();


        System.out.println("\n9. МЕДИЧНА СИСТЕМА");
        PatientRecord pr = new PatientRecord("P101", "Olga");
        pr.displayConfidentialInfo();
        pr.saveToDatabase();


        System.out.println("\n10. ІГРОВА СИСТЕМА");
        Warrior w1 = new Warrior("Kratos", 100);
        // Виправлено: Mage тепер знайдено
        Character c2 = new Mage("Gandalf", 80);
        w1.attack(c2);
        c2.defend();
        w1.levelUp();
        System.out.println("   Gandalf Health after attack: " + c2.getHealth());

    }
}