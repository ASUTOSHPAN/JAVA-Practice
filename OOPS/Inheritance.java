// Single Level Inheritance

// 1. Create a class named Person with an instance variable name and a method introduce() that prints a greeting using the person's name.
// Create another class named Professor that inherits from Person. Add an instance variable department 
// and a method conductLecture() that prints the professor's name along with a message indicating that they are conducting a lecture.
//In the main() method: 1. Create an object of the Professor class.
// 2. Initialize the professor's name and department.
// 3. Call the introduce() method inherited from Person.
// 4. Print the professor's name and department.
// 5. Call the conductLecture() method.
// class Person {
//     String name;
//     public void introduce() {
//         System.out.println("Hello, my name is " + name + " .");
//     }
// }

// class Professor extends Person {
//     String department;
//     public void conductLecture() {
//         System.out.println(name + " is conducting the lecture.");
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Professor professor = new Professor();
//         professor.name = "Asutosh";
//         professor.department = "IT";
//         professor.introduce();
//         System.out.println("Professor name: " + professor.name);
//         System.out.println("Department: " + professor.department);
//         professor.conductLecture();
//     }
// }

// 2. Create a class named Person with the following: Instance variables name (String) and age (int).
// A method display() that prints the person's name and age. Create a class named Student that inherits from Person.
// Add an instance variable studentId (String). Override the display() method to print the person's name, age, and student ID.
// In the main() method:
// 1. Create an object of the Student class.
// 2. Initialize the name, age, and student ID.
// 3. Call the display() method to print all the details.
// class Person {
//     String name;
//     int age;
//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age);
//     }
// }
// class Student extends Person {
//     String studentId;
//     @Override
//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age + ", StudentId: " + studentId);
//     }
// }
// public class Inheritance{
//     public static void main(String[] args) {
//         Student student = new Student();
//         student.name = "Ashu";
//         student.age = 19;
//         student.studentId = "101";
//         student.display();
//     }
// }

// Multi-Level Inheritance
// 3. Create a class named Person with the following: - Instance variables id (int) and name (String).
// A method introduce() that prints a greeting using the person's name. Create a class named Employee that inherits from Person.
// Add an instance variable department (String). Create a method work() that prints the employee's 
// name along with a message indicating that they are working. Create a class named Manager that inherits from Employee.
// Add an instance variable teamSize (int). Create a method conductMeeting() that prints the manager's name and team size.
// In the main() method:
// 1. Create an object of the Manager class.
// 2. Initialize the ID, name, department, and team size.
// 3. Print all the manager's details.
// 4. Call the introduce(), work(), and conductMeeting() methods.
// class Person{
//     int id;
//     String name;
//     public void introduce() {
//         System.out.println("Hello, my name is " + name + ".");
//     }
// }
// class Employee extends Person{
//     String department;
//     public void work() {
//         System.out.println(name + " is working.");
//     }
// }
// class Manager extends Employee{
//     int teamSize;
//     public void conductMeeting() {
//         System.out.println(name + " is conducting a meeting with a team size of " + teamSize + ".");
//     }
// }
// public class Inheritance{
//     public static void main(String[] args) {
//         Manager manager = new Manager();
//         manager.id = 101;
//         manager.name = "Alice Johnson";
//         manager.department = "Management";
//         manager.teamSize = 5;
//         System.out.println("Manager Id: " + manager.id);
//         System.out.println("Manager Name: " + manager.name);
//         System.out.println("Department: " + manager.department);
//         System.out.println("Team Size: " + manager.teamSize);
//         manager.introduce();
//         manager.work();
//         manager.conductMeeting();
//     }
// }

// 4.Create a class named Person with the following: Instance variables name (String) and age (int).
// A method display() that prints the person's name and age. Create a class named Student that inherits from Person.
// Add an instance variable studentId (String). Override the display() method to print the person's name, age, and student ID.
// Create another class named GraduateStudent that inherits from Student. Add an instance variable graduationYear (int).// Override the display() method to print the person's name, age, student ID, and graduation year.
// In the main() method:
// 1. Create an object of the Person class and initialize its name and age.
// 2. Create an object of the Student class and initialize its name, age, and student ID.
// 3. Create an object of the GraduateStudent class and initialize its name, age, student ID, and graduation year.
// 4. Call the display() method for each object to print their respective details. 
// class Person {
//     String name;
//     int age;

//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age);
//     }
// }

// class Student extends Person {
//     String studentId;

//     @Override
//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age + ", Student Id: " + studentId);
//     }
// }

// class GraduateStudent extends Student {
//     int graduationYear;

//     @Override
//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age + ", Student Id: " + studentId + ", Graduation Year: "
//                 + graduationYear);
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Person person = new Person();
//         person.name = "John Doe";
//         person.age = 20;
//         Student student = new Student();
//         student.name = "Ashutosh";
//         student.age = 19;
//         student.studentId = "101";
//         GraduateStudent graduateStudent = new GraduateStudent();
//         graduateStudent.name = "Siku";
//         graduateStudent.age = 22;
//         graduateStudent.studentId = "102";
//         graduateStudent.graduationYear = 2023;
//         person.display();
//         student.display();
//         graduateStudent.display();
//     }
// }

//Heirarchical Inheritance
// 5.Create a class named Person with the following: An instance variable name of type String.
// A method introduce() that prints a greeting using the person's name.
// Create two classes, Professor and Student, that inherit from the Person class.
//Professor class: - Add an instance variable department of type String.
//- Create a method conductLecture() that prints the professor's name along with a message 
// indicating that they are conducting a lecture.
// Student class:- Add an instance variable major of type String.
// Create a method attendLecture() that prints the student's name along with a message indicating that they are attending a lecture.
// In the main() method:
// 1. Create an object of the Professor class.
// 2. Initialize the professor's name and department.
// 3. Call the introduce() and conductLecture() methods.
// 4. Create an object of the Student class.
// 5. Initialize the student's name and major.
// 6. Print the student's name and major.
// 7. Call the introduce() and attendLecture() methods.

// class Person {
//     String name;
//     public void introduce() {
//         System.out.println("Hello, my name is " + name + ".");
//     }
// }
// class Professor extends Person {
//     String department;
//     public void conductLecture() {
//         System.out.println(name + " is conducting a lecture.");
//     }
// }
// class Student extends Person {
//     String major;
//     public void attendLecture() {
//         System.out.println(name + " is attending a lecture.");
//     }
// }
// public class Inheritance {
//     public static void main(String[] args) {
//         Professor professor = new Professor();
//         professor.name = "Harish Pathak";
//         professor.department = "Computer Science";
//         professor.introduce();
//         professor.conductLecture();
//         Student student = new Student();
//         student.name = "Ashutosh";
//         student.major = "Computer Science";
//         System.out.println("Student Name: " + student.name);
//         System.out.println("Major: " + student.major);
//         student.introduce();
//         student.attendLecture();
//     }
// }

// 6.Create a class named Person with the following:- Instance variables name (String) and age (int).
//- A method display() that prints the person's name and age.
// Create two classes, Student and Teacher, that inherit from the Person class.
// Student class:- Add an instance variable studentId (String).
// - Override the display() method to print the person's name, age, and student ID.
// Teacher class:- Add an instance variable subject (String).
// - Override the display() method to print the person's name, age, and subject.
// In the main() method:
// 1. Create an object of the Person class and initialize its name and age.
// 2. Create an object of the Student class and initialize its name, age, and student ID.
// 3. Create an object of the Teacher class and initialize its name, age, and subject.
// 4. Call the display() method for each object to print their respective details.

// class Person {
//     String name;
//     int age;
//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age);
//     }
// }

// class Student extends Person {
//     String studentId;
//     @Override
//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age + ", Student Id: " + studentId);
//     }
// }

// class Teacher extends Person {
//     String subject;
//     @Override
//     public void display() {
//         System.out.println("Name: " + name + ", Age: " + age + ", Subject: " + subject);
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Person person = new Person();
//         person.name = "John";
//         person.age = 50;
//         Student student = new Student();
//         student.name = "Alice";
//         student.age = 22;
//         student.studentId = "S1234";
//         Teacher teacher = new Teacher();
//         teacher.name = "Mr. Smith";
//         teacher.age = 45;
//         teacher.subject = "Java";
//         person.display();
//         student.display();
//         teacher.display();
//     }
// }

// 7. Create a class named Person with an instance variable name of type String and a method introduce() 
// that prints a greeting using the person's name. 
// Ceate a class named Professor that inherits from Person and adds an instance variable department of type String
// and a method conductLecture() that prints the professor's name along with a message indicating 
// that they are conducting a lecture. Create a class named Student that inherits from Person and adds an 
// instance variable major of type String and a method attendLecture() that prints the student's name along 
// with a message indicating that they are attending a lecture.
// Create another class named ResearchAssistant that inherits from Student and adds an instance variable
// researchTopic of type String and a method conductLecture() that prints the research assistant's 
// name along with a message indicating that they are conducting a lecture.
// In the main() method:
// 1. Create an object of the Professor class and initialize its name and department.
// 2. Call the introduce() and conductLecture() methods.
// 3. Create an object of the Student class and initialize its name and major.
// 4. Call the introduce() and attendLecture() methods.
// 5. Create an object of the ResearchAssistant class and initialize its name, major, and research topic.
// 6. Call the introduce(), attendLecture(), and conductLecture() methods.
// class Person{
//     String name;
//     public  void introduce() {
//         System.out.println("Hello, my name is " + name + ".");
//     }
// }
// class Professor extends Person{
//     String department;
//     public void conductLecture() {
//         System.out.println(name + " is conducting a lecture.");
//     }
// }
// class Student extends Person{
//     String major;
//     public void attendLecture() {
//         System.out.println(name + " is attending a lecture.");
//     }
// }
// class ResearchAssistant extends Student{
//     String researchTopic;
//     public void conductLecture() {
//         System.out.println(name + " is conducting a lecture as a researchAssistant.");
//     }
// }
// public class Inheritance{
//     public static void main(String[] args) {
//         Professor professor = new Professor();
//         professor.name = "Harish Pathak";
//         professor.department = "Computer Science";
//         System.out.println("Professor Name: " + professor.name);
//         System.out.println("Professor Department: " + professor.department);
//         professor.introduce();
//         professor.conductLecture();
//         System.out.println(".............");
//         Student student = new Student();
//         student.name = "Priya Sharma";
//         student.major = "Computer Science";
//         System.out.println("Student Name: " + student.name);
//         System.out.println("Student Major: " + student.major);
//         student.introduce();
//         student.attendLecture();
//         System.out.println(".............");
//         ResearchAssistant ra = new ResearchAssistant();
//         ra.name = "John Doe";
//         ra.major = "Computer Science";
//         ra.researchTopic = "AI";
//         System.out.println("Assistant Name: " + ra.name);
//         System.out.println("Major: " + ra.major);
//         System.out.println("Research Topic: " + ra.researchTopic);
//         ra.introduce();
//         ra.attendLecture();
//         ra.conductLecture();
//     }
// }

// Constructor Chaining in Inheritance using super() keyword: //////////////////
//8. Create a base class Vehicle with the following data members:
// - make (String)
// - model (String)
// - year (int)
// Create a parameterized constructor in the Vehicle class to initialize these variables.
// Create a derived class Car that extends Vehicle and contains an additional data member seatingCapacity (int).
// Create a derived class Truck that extends Vehicle and contains an additional data member payLoadCapacity (double).
// Use the super() keyword in the constructors of Car and Truck to initialize the parent class variables.
// Create a displayDetails() method in both derived classes to display their respective vehicle details.
// In the main() method, create objects of Car and Truck and display their details.

// class Vehicle {
//     String make;
//     String model;
//     int year;

//     public Vehicle(String make, String model, int year) {
//         this.make = make;
//         this.model = model;
//         this.year = year;
//     }
// }

// class Car extends Vehicle {
//     int seatingCapacity;

//     public Car(String make, String model, int year, int seatingCapacity) {
//         super(make, model, year);
//         this.seatingCapacity = seatingCapacity;
//     }

//     public void displayDetails() {
//         System.out.println("Car make: " + this.make);
//         System.out.println("Car model: " + this.model);
//         System.out.println("Manufacturing Year: " + this.year);
//         System.out.println("Seating Capacity: " + this.seatingCapacity);
//     }
// }

// class Truck extends Vehicle {
//     double payLoadCapacity;

//     public Truck(String make, String model, int year, double payLoadCapacity) {
//         super(make, model, year);
//         this.payLoadCapacity = payLoadCapacity;
//     }

//     public void displayDetails() {
//         System.out.println("Truck make: " + this.make);
//         System.out.println("Truck model: " + this.model);
//         System.out.println("Manufacturing Year: " + this.year);
//         System.out.println("Payload Capacity: " + this.payLoadCapacity + "tons");
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Car car1 = new Car("Tata", "Harrier", 2026, 7);
//         car1.displayDetails();
//         Truck truck1 = new Truck("Tata", "T-407", 2023, 1.2);
//         truck1.displayDetails();
//     }
// }

// Constructor Chaining in Inheritance using this() keyword: //////////////////
// 9. Write a Java program to create a class named Course that stores the following details:
// - courseName (String)
// - courseCode (String)
// - enrollmentLimit (int)
// Requirements:
// 1. Create a constructor that accepts only courseName and sets the default courseCode to "UnSet" and enrollmentLimit to 100.
// 2. Create a constructor that accepts courseName and courseCode and sets the default enrollmentLimit to 100.
// 3. Create a constructor that accepts all three parameters: courseName, courseCode, and enrollmentLimit.
// 4. Use constructor chaining with the this() keyword to avoid code duplication.
// 5. Create a displayDetails() method to print all course information.
// 6. In the main() method, create three objects using each constructor and display their details.

// class Course {
//     String courseName;
//     String courseCode;
//     int enrollmentLimit;

//     public Course(String courseName) {
//         this(courseName, "UnSet", 100);
//     }

//     public Course(String courseName, String courseCode) {
//         this(courseName, courseCode, 100);
//     }

//     public Course(String courseName, String courseCode, int enrollmentLimit) {
//         this.courseName = courseName;
//         this.courseCode = courseCode;
//         this.enrollmentLimit = enrollmentLimit;
//     }

//     public void displayDetails() {
//         System.out.println("Course Name: " + courseName);
//         System.out.println("Course Code: " + courseCode);
//         System.out.println("Enrollment Limit: " + enrollmentLimit);
//         System.out.println(".................");
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Course course1 = new Course("Introduction to Java.");
//         course1.displayDetails();
//         Course course2 = new Course("Advanced Java", "JAVA102");
//         course2.displayDetails();
//         Course course3 = new Course("DataStructure", "103", 30);
//         course3.displayDetails();
//     }
// }

//10. Hotel Booking System: Create a class named Hotel that represents a hotel room with the following attributes:
// - roomType (String): The type of the hotel room (e.g., "AC Hotel", "Standard", "Luxurious").
// - roomRate (double): 
// - roomNumber (int): 
// Implement the following constructors in the Hotel class:
// 1. A constructor that accepts only roomType and sets default values for roomRate (e.g., 700.0) and roomNumber (e.g., 101).
// 2. A constructor that accepts roomType and roomRate, and sets a default value for roomNumber (e.g., 101).
// 3. A constructor that accepts roomType, roomRate, and roomNumber.
// Use constructor chaining with the this() keyword to avoid code duplication.
// Implement a method displayHotelDetails() that prints the details of the hotel room.
// In the main() method, create three objects of the Hotel class using each constructor and display their details.
// 
// class Hotel {
//     String roomType;
//     double roomRate;
//     int roomNumber;

//     public Hotel(String roomType) {
//         this(roomType, 700.0, 101);
//     }

//     public Hotel(String roomType, double roomRate) {
//         this(roomType, roomRate, 101);
//     }

//     public Hotel(String roomType, double roomRate, int roomNumber) {
//         this.roomType = roomType;
//         this.roomRate = roomRate;
//         this.roomNumber = roomNumber;
//     }

//     public void displayHotelDetails() {
//         System.out.println("Hotel Room Type: " + roomType);
//         System.out.println("Room Rate: " + roomRate);
//         System.out.println("Room Number: " + roomNumber);
//         System.out.println("...................");
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Hotel hotel1 = new Hotel("AC Hotel");
//         hotel1.displayHotelDetails();
//         Hotel hotel2 = new Hotel("Standard", 1200);
//         hotel2.displayHotelDetails();
//         Hotel hotel3 = new Hotel("Luxurious", 2500, 103);
//         hotel3.displayHotelDetails();
//     }
// }


// Demonstrating Inherited, Overriden, and Child-Specific Methods in Java//////////////

// Create a base class Parent with a method inheritedMethod() & method overriddenMethod().
// Then create a derived class child that overrides the overriddenMethod() and adds a new method childSpecificMethod().
// Demonstrate the use of inherited, overridden, and child-specific methods in the main() method by creating an object 
// of the Child class and calling all three methods.
// class Parent {
//     public void inheritedMethod() {
//         System.out.println("This is the inherited method from parent.");
//     }

//     public void overriddenMethod() {
//         System.out.println("This is the overridden method in Parent.");
//     }
// }

// class Child extends Parent {
//     public void overriddenMethod() {
//         System.out.println("This is the overridden method in Child.");
//     }

//     public void childSpecificMethod() {
//         System.out.println("This is a Child specific method.");
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Child child1 = new Child();
//         child1.inheritedMethod();
//         child1.overriddenMethod();
//         child1.childSpecificMethod();
//     }
// }