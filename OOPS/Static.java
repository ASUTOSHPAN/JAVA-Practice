package OOPS;

// public class Static {
//     public static void main(String[] args) {
//         Program.display1();
//         Program p1 = new Program();
//         p1.display2();
//     }
// }

// class Program {
//     static int a;
//     static {
//         System.out.println("In the static block.");
//         a = 10;
//     }

//     static void display1() {
//         System.out.println("In the static method.");
//         System.out.println(a);
//     }
//     int b;
//     {
//         System.out.println("In the non-static block.");
//         b = 20;
//     }
//     public void display2() {
//         System.out.println("In the non-static method.");
//         System.out.println(b);
//     }
// }

// 2. You need to create a class called "ClassRoom" that has a static variable
// "totalAttendance" and a non-static variable "classroomAttendance".
// The class should have a method "markAttendance" that increments both variables by 1.
// The class should also have a method "displayAttendance" that displays the values of both variables.

// public class Static {
//     public static void main(String[] args) {
//         ClassRoom classroom = new ClassRoom();
//         classroom.markAttendance();
//         classroom.displayAttaendance();
//     }
// }

// class ClassRoom {
//     static int totalAttendance = 0;
//     int classroomAttendance = 0;

//     void markAttendance() {
//         classroomAttendance++;
//         totalAttendance++;
//     }

//     void displayAttaendance() {
//         System.out.println("Attendance in this class room: " + classroomAttendance);
//         System.out.println("Attendance in School: " + totalAttendance);
//     }
// }

// // 3. You need to create a simple calculator that can perform basic arithmetic operations
// // (addition, subtraction, multiplication, and division) using static methods.
// // The user should be able to input two numbers and choose the operation they want to perform.
// // The program should then display the result of the operation.

// import java.util.Scanner;
// public class Static {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the operation: ");
//         String operation = sc.next();
//         System.out.println("Enter 1st number: ");
//         int a = sc.nextInt();
//         System.out.println("Enter 2nd number: ");
//         int b = sc.nextInt();
//         if (operation.equals("Addition")) {
//             Operations.Addition(a, b);
//         } else if (operation.equals("Subtraction")) {
//             Operations.Subtraction(a, b);
//         } else if (operation.equals("Multiplication")) {
//             Operations.multilplication(a, b);
//         } else if (operation.equals("Division")) {
//             Operations.division(a, b);
//         } else {
//             System.out.println("Invalid Operation. Operation should be Addition/Subtraction/ Multiplication/ Division.");
//         }
//         sc.close();
//     }
// }

// class Operations {
//     static void Addition(int a, int b) {
//         System.out.println("The addition is: " + (a + b));
//     }

//     static void Subtraction(int a, int b) {
//         System.out.println("The subtraction is: " + (a - b));
//     }

//     static void multilplication(int a, int b) {
//         System.out.println("The multilplication is: " + (a * b));
//     }

//     static void division(int a, int b) {
//         System.out.println("The Division is: " + (a / b));
//     }
// }

// // 4. Implement a class Coniguration with a static block that initializes static variables.
// // Inside the block assign the variable the value 1024
// // Then use this variable in the main method to display its value.
// public class Static {
//     public static void main(String[] args) {
//         System.out.println("Configuration Setting is: " + Configuration.config());
//     }
// }

// class Configuration {
//     static int config;
//     static {
//         config = 1024;
//     }

//     static int config() {
//         return config;
//     }
// }

// // 5. You need to demonstrate the use of a static block to initialize database configuration settings.
// // Implement a class DatabaseConfig with a static block that initializes static variables for database URL.
// // Then use these variables in the main method to display their values in the desired format.

// public class Static {
//     public static void main(String[] args) {
//         System.out.println("Database URL: " + DatabaseConfig.URL);
//         System.out.println("UserName: " + DatabaseConfig.Username);
//         System.out.println("Password: " + DatabaseConfig.password);
//     }
// }

// class DatabaseConfig {
//     static String URL;
//     static String Username;
//     static String password;
//     static {
//         URL = "jdbc:mysql://localhost:3306/mydatabase";
//         Username = "Asu";
//         password = "Asu123";
//     }
// }

//6. Implement a class AppConfig with a static block that initializes static variables for appname, Version, Environment.
// Then use these variables in the main method to display their values in the desired format.

// class AppConfig {
//     static String appname;
//     static String Version;
//     static String Environment;
//     static {
//         appname = "MyApp";
//         Version = "1.0";
//         Environment = "Production";
//     }
// }

// public class Static {
//     public static void main(String[] args) {
//         System.out.println("App name: " + AppConfig.appname);
//         System.out.println("App-Version: " + AppConfig.Version);
//         System.out.println("Environment: " + AppConfig.Environment);
//     }
// }

//7. Implememnt a class called MathOperations with static method that takes 2
// integers as input & returns their sum.
// In the main method, call this static method & display the result in the desired format.

// import java.util.Scanner;

// public class Static {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter 2 numbers: ");
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         System.out.println("The sum of " + a + " & " + b + " is: " +
//                 MathOperation.sum(a, b));
//     }
// }

// class MathOperation {
//     static int sum(int a, int b) {
//         return a + b;
//     }
// }

// //8. Implement a class called TemperatureConverter with static methods to convert temperature between Celsius and Fahrenheit.
// // In the main method, call these static methods based on user input and
// display converted temperature in the desired format.

// import java.util.Scanner;

// public class Static {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the scale (C/F).");
//         String Scale = sc.next();
//         System.out.println("Enter the temperature: ");
//         double temperature = sc.nextDouble();
//         if (Scale.equals("C")) {
//             System.out.println("Temperature in fahrenhite: " +
//                     TemperatureConverter.celciusToFahrenheit(temperature));
//         } else if (Scale.equals("F")) {
//             System.out.println("Temperature in Celcius: " +
//                     TemperatureConverter.fahrenheitToCelcius(temperature));
//         }
//         sc.close();
//     }
// }

// class TemperatureConverter {
//     public static double celciusToFahrenheit(double celcius) {
//         return (celcius * 9 / 5) + 32;
//     }

//     public static double fahrenheitToCelcius(double fahrenheit) {
//         return (fahrenheit - 32) * 5 / 9;
//     }
// }

// //9. Implement a class called AreaCalculator with static methods to calculate the
// // area of a rectangle & Circle. In the main method, call these static methods &
// // display the results based on user input in the desired format.
// import java.util.Scanner;

// public class Static {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the shape (Rectangle/ Circle): ");
//         String shape = sc.next();
//         if (shape.equals("Rectangle")) {
//             System.out.println("Enter length & width: ");
//             int l = sc.nextInt();
//             int w = sc.nextInt();
//             System.out.println("Area of a Rectangle: " +
//                     AreaCalculator.areaOfRectangle(l, w));
//         } else if (shape.equals("Circle")) {
//             System.out.println("Enter the radius: ");
//             int r = sc.nextInt();
//             System.out.println("The area of a Circle is: " +
//                     AreaCalculator.areaOfCircle(r));
//         } else {
//             System.out.println("Invalid shape.");
//         }
//         sc.close();
//     }
// }

// class AreaCalculator {
//     public static int areaOfRectangle(int a, int b) {
//         return a * b;
//     }

//     public static double areaOfCircle(int r) {
//         return (Math.PI * r * r);
//     }
// }

// 10. Declare a class named "Counter" with an integer variable count initializes to 0.
// Define a Static method increment() inside the class that increments count by 1 with help of post-increment.
// Inside the main() method of another class Main, call the static method 
// increment() from the Counter class twice.Print the value of count after the call.

// public class Static {
//     public static void main(String[] args) {
//         Counter.increment();
//         System.out.println(Counter.count);
//         Counter.increment();
//         System.out.println(Counter.count);
//     }
// }

// class Counter {
//     static int count = 0;

//     public static void increment() {
//         count++;
//         count++;
//     }
// }

//11. Create a rectangle class with private fields for length & width. 
// Provide public methods to acceess & modify these fields, & calculate the area.
// In the main method, create a rectangle object as rec1, set the length 5.0 & 3.0 & display the initial rectangle details.
// public class Static {
//     public static void main(String[] args) {
//         Rectangle rec1 = new Rectangle();
//         rec1.setLength(5.0);
//         rec1.setWidth(3.0);
//         System.out.println("Initial Rectangle details: ");
//         System.out.println("Lenght: " + rec1.getLength());
//         System.out.println("width: " + rec1.getWidth());
//         System.out.println("Area: " + rec1.calculateArea());
//     }
// }

// class Rectangle {
//     private double length;
//     private double width;

//     public double getLength() {
//         return length;
//     }

//     public double getWidth() {
//         return width;
//     }

//     public void setLength(double l) {
//         length = (l >= 0) ? l : 0.0;
//     }

//     public void setWidth(double w) {
//         width = (w >= 0) ? w : 0.0;
//     }

//     public double calculateArea() {
//         return length * width;
//     }
// }

// 12. Create a student class with private fields for roll number, name & age. 
// Create public getter methods fields & create public setter methods for name & age. 
// In the main() method, create a student object,set the values using setter methods & display the initial Students. 

// public class Static {
//     public static void main(String[] args) {
//         Student student = new Student();
//         student.setRollNumber(101);
//         student.setName("John Doe");
//         student.setAge(20);

//         System.out.println("Student Roll Number: " + student.getRollNumber());
//         System.out.println("Student Name: " + student.getName());
//         System.out.println("Student Age: " + student.getAge());
//     }
// }

// class Student {
//     private int rollNumber;
//     private String name;
//     private int age;

//     public int getRollNumber() {
//         return rollNumber;
//     }

//     public String getName() {
//         return name;
//     }

//     public int getAge() {
//         return age;
//     }

//     public void setRollNumber(int rollN) {
//         rollNumber = rollN;
//     }

//     public void setName(String n) {
//         name = n;
//     }

//     public void setAge(int a) {
//         if (a >= 0) {
//             age = a;
//         } else {
//             System.out.println("Age cannot be negative.");
//         }
//     }
// }


// 12. Create a class called "Temperature" that has a private field for temperature in Celsius.
// Provide public getter & setter methods for this field. 
// The class should also have a method to convert the temperature to Fahrenheit.
// In the main() method, create a Temperature object, set the temperature in Celsius, and display both Celsius & Fahrenheit values.
// 
class Temperature {
    private double celcius;

    public double getCelcius() {
        return celcius;
    }

    public void setCelcius(double cel) {
        celcius = cel;
    }

    public double getFahrenheit() {
        return (celcius * 9 / 5) + 32;
    }
}
public class Static {
    public static void main(String[] args) {
        Temperature temp1 = new Temperature();
        temp1.setCelcius(25.0);
        System.out.println("Initial Temperature: ");
        System.out.println("Celcius: " + temp1.getCelcius() + " C");
        System.out.println("Fahrenheit: " + temp1.getFahrenheit() + " F");
    }
}