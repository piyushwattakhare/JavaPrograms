package Arrays;

public class student {
    String name;
    int age;
    int year;
    String degree;
    final String college = "JIT";
    String blood;
    char gender;
    int roll;
    int marks;

    public student() {}

   
    public student(String name, int age, int year, String degree, int marks, String blood, char gender, int roll) {
        this.name = name;
        this.age = age;
        this.year = year;
        this.degree = degree;
        this.marks = marks;
        this.blood = blood;
        this.gender = gender;
        this.roll = roll;
    }

    @Override
    public String toString() {
        return "[Name=" + name + ", Age=" + age + ", Year=" + year +
               ", Degree=" + degree + ", College=" + college +
               ", Blood=" + blood + ", Gender=" + gender +
               ", Roll=" + roll + ", Marks=" + marks + "]";
    }

    public void displayStudent() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Degree: " + degree);
        System.out.println("College: " + college);
        System.out.println("Blood: " + blood);
        System.out.println("Gender: " + gender);
        System.out.println("Roll No.: " + roll);
        System.out.println("Marks: " + marks);
    }
}
