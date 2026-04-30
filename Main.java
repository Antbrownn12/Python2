class Exercise1_Student {
    private String name;
    private double gpa;
    protected boolean isActive;

    public Exercise1_Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
        this.isActive = true;
    }

    public String getStatus() {
        String status = isActive ? "Active" : "Inactive";
        return name + " is currently " + status + " with a " + gpa + " GPA.";
    }
}

class Exercise2_GradStudent extends Exercise1_Student {
    private String researchLab;

    public Exercise2_GradStudent(String name, double gpa, String researchLab) {
        super(name, gpa);
        this.researchLab = researchLab;
    }

    @Override
    public String getStatus() {
        String baseStatus = super.getStatus();
        return baseStatus + " They research in the " + researchLab + " lab.";
    }
}

class Robot {
    public String getStatus() {
        return "BEEP BOOP. Robot systems nominal.";
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Exercise 1 & 2: Classes and Inheritance ---");

        Exercise1_Student student1 = new Exercise1_Student("John Doe", 2.8);
        Exercise2_GradStudent student2 = new Exercise2_GradStudent("Jane Smith", 4.0, "Cybersecurity");

        System.out.println(student1.getStatus());
        System.out.println(student2.getStatus());

        System.out.println("\n--- Exercise 3: Polymorphism ---");

        Exercise1_Student undergrad = new Exercise1_Student("Alice", 3.5);
        Exercise2_GradStudent grad = new Exercise2_GradStudent("Bob", 3.9, "AI Data");
        Robot bot = new Robot();

        System.out.println(undergrad.getStatus());
        System.out.println(grad.getStatus());
        System.out.println(bot.getStatus());
    }
}