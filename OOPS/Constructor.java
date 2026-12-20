package OOPS;

// Create a class named"Employee" with a parametrized constructor to initialize the employees details such as name, Id and department.Declare 3 instances variables:
// empName(String), empId(int), empDepartment(String). These variables will store the employees name, id, department.
// Create a constructor with three parameters: String name, int Id, & String
// Department. Inside the constructor, assign the parameter values to the instance variables. Create a method displayDetails(): In the main() method,
// create two Employee objects with different details and call the displayDetails() method for each object to print their information.
// public class Constructor {
//     public static void main(String[] args) {
//         Employee emp1 = new Employee("John Doe", 101, "Engineering");
//         emp1.displayDetails();
//         Employee emp2 = new Employee("Jane Smith", 102, "Marketing");
//         emp2.displayDetails();
//     }
// }

// class Employee {
//     String empName;
//     int empId;
//     String empDepartment;

//     public Employee(String name, int id, String depart) {
//         empName = name;
//         empId = id;
//         empDepartment = depart;
//     }

//     public void displayDetails() {
//         System.out.println("Employee Name: " + empName);
//         System.out.println("Employee ID: " + empId);
//         System.out.println("Employee Department: " + empDepartment);
//         System.out.println("--------------------------------------------------");
//     }
// }


// 2.Create the student class with a parametrized constructor to initialize the student details such as name, roll number and course name.
// Create a method displayDetails(): In the main() method, create two Student objects with different details and call the
// displayDetails() method for each object to print their information.

// class Student {
//     String studentName;
//     int rollNumber;
//     String courseName;

//     public Student(String name, int rollNo, String course) {
//         studentName = name;
//         rollNumber = rollNo;
//         courseName = course;
//     }

//     public void displayDetails() {
//         System.out.println("Student Name: " + studentName);
//         System.out.println("Roll Number: " + rollNumber);
//         System.out.println("Course Name: " + courseName);
//         System.out.println(".....................");
//     }
// }

// public class Constructor {
//     public static void main(String[] args) {
//         Student student = new Student("Anju", 101, "Dancer");
//         student.displayDetails();
//         Student student2 = new Student("Ashu", 101, "B.tech");
//         student2.displayDetails();
//     }
// }


// 3. Create a class named Product, declare three instance variables as productName, productPrice, productCategory.
// Inside the constructor use this keyword to assign the parameter values to the instance variables.
// Create a method displayDetails(): this method should print out the details off the product.
// In the main() method, create 3 product objects using the parameterised constructor
// and call the displayDetails() method for each object to print their information.

// public class Constructor {
//     public static void main(String[] args) {
//         Product pr1 = new Product("Badminton", 20.0, "Sports");
//         pr1.displayDetails();
//         Product pr2 = new Product("Bat", 850.50, "Sports");
//         pr2.displayDetails();
//     }
// }

// class Product {
//     String productName;
//     double productPrice;
//     String productCategory;

//     public Product(String productName, double productPrice, String productCategory) {
//         this.productName = productName;
//         this.productPrice = productPrice;
//         this.productCategory = productCategory;
//     }

//     public void displayDetails() {
//         System.out.println("Product name: " + this.productName);
//         System.out.println("Product Price: " + this.productPrice);
//         System.out.println("Category: " + this.productCategory);
//         System.out.println("...................");
//     }
// }

// 4. Create a class named "Book", declare 3 instance variables:
// bookTitle(String), bookAuthor(String), bookPrice(double).
// These variables will store the book's title, author & price. Create a constructor with 3 parameter .
// Inside the constructor, use this keyword to assign the parameter values to the instance variables. Create method displayDetails():
// & should print bookTitle, bookAuthor, bookPrice. In the main method() create 3 Book object & call the displayObject.


// class Book {
//     String bookTitle;
//     String bookAuthor;
//     double bookPrice;

//     public Book(String bookTitle, String bookAuthor, double bookPrice) {
//         this.bookTitle = bookTitle;
//         this.bookAuthor = bookAuthor;
//         this.bookPrice = bookPrice;
//     }

//     public void displayDetails() {
//         System.out.println("Book Title: " + this.bookTitle);
//         System.out.println("Book Author: " + this.bookAuthor);
//         System.out.println("Price: " + this.bookPrice);
//         System.out.println("..................");
//     }
// }

// public class Constructor {
//     public static void main(String[] args) {
//         Book book1 = new Book("Flemingo", "Asutosh", 250.0);
//         book1.displayDetails();
//         Book book2 = new Book("Flemingo", "Asutosh", 250.0);
//         book2.displayDetails();
//         Book book3 = new Book("Flemingo", "Asutosh", 250.0);
//         book3.displayDetails();
//     }
// }



// Create the notifications class: The class should have 3 instance variables: message(String), repeatCount(int), hasCustommessage(boolean).
// These variables will store the notifications message, the number of times the message should be repeated, 
// and whether the notification has a custom message. Define the Constructors
// Default Constructor with No parameters. Set: message = "No new notification", repeat Count = 0, hasCustomMessage = false.
// Constructor with One String Parameter. Set: message to the passed string, repeatCount = 0, hasCustomMessage = true.
// Define the constructor with a String parameter & int parameter that sets the message to the passed String & repeatCount to the passed integer,
// & hasCustomMessage to true. 
// Create a method displayNotification(): This method should print the notification message & the repeat count(if(repeatCount > 0)).
// I the main() method, create 3 notification objects using the different constructors and call the displayNotification() 
// method for each object to print their information.

// class Notification {
//     String message;
//     int repeatCount;
//     boolean hasCustomMessage;
//     public Notification() {
//         message = "No new notifications";
//         repeatCount = 0;
//         hasCustomMessage = false;
//     }
//     public Notification(String message) {
//         this.message = message;
//         repeatCount = 0;
//         hasCustomMessage = true;
//     }
//     public Notification(String message, int repeatCount) {
//         this.message = message;
//         this.repeatCount = repeatCount;
//         hasCustomMessage = true;
//     }
//     public void displayNotification() {
//         System.out.println("Notification: " + message);
//         if(repeatCount > 0) {
//             System.out.println("Repeat Count: " + repeatCount);
//         }
//     }
// }
// public class Constructor{
//     public static void main(String[] args) {
//         Notification notification1 = new Notification();
//         notification1.displayNotification();
//         Notification notification2 = new Notification("Meeting at 10 AM.");
//         notification2.displayNotification();
//          Notification notification3 = new Notification("Submit report.", 2);
//         notification3.displayNotification();
//     }
// }

// 5. Create a class named "Event", declare 3 instance variables: eventName(String), participants(int), hasCustomName(boolean).
// These variables will store the event's name, number of participants & whether the event has a custom name.
// Create a default constructor that initializes the eventName to "General Assembly", participants to 50, and hasCustomName to false.
// Create a constructor with one String parameter that initializes the eventName to the passed string, participants to 50, and hasCustomName to true. 
// Create a constructor with two parameters (String eventName, int participants) that initializes the eventName to the passed string, 
// participants to the passed integer, and hasCustomName to true. 
// Create a method displayEventDetails() that prints the event's name and number of participants. 
// In the main() method, create three Event objects using the different constructors and call the displayEventDetails() method 
// for each object to print their information.
// class Event{
//     String eventName;
//     int participants;
//     boolean hasCustomName;
//     public Event() {
//         eventName = "General Assembly";
//         participants = 50;
//         hasCustomName = false;
//     }
//     public Event(String eventName) {
//         this.eventName = eventName;
//         participants = 50;
//         hasCustomName = true;
//     }
//     public Event(String eventName, int participants) {
//         this.eventName = eventName;
//         this.participants = participants;
//         hasCustomName = true;
//     }
//     public void displayEventDetails() {
//         System.out.println("Event: " + eventName);
//         System.out.println("Participants: " + participants);
//         System.out.println("......................");
//     }
// }
// public class Constructor {
//     public static void main(String[] args) {
//         Event event1 = new Event();
//         event1.displayEventDetails();
//         Event event2 = new Event("Birthday", 30);
//         event2.displayEventDetails();
//         Event event3 = new Event("Meeting");
//         event3.displayEventDetails();
//     }
// }


//Copy Constructor:
// Create a class Book, declare two instance variables: title(String), pages(int). These variables will store the book's title and number of pages.
// Create a constructor with two parameters (String title, int pages) that initializes the title and pages instance variables.
//  Create a copy constructor that takes another Book object as a parameter and initializes the title and pages instance
class Book {
    String title;
    int pages;
    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }
    public Book(Book b) {
        this.title = b.title;
        this.pages = b.pages;
    }
    public void display() {
        System.out.println("Book Title: " + title + ", " + "& pages: " + pages);
    }
}
public class Constructor {
    public static void main(String[] args) {
        Book b1 = new Book("full tack", 300);
        b1.display();
        Book b2 = new Book(b1);
        b2.display();
    }
}           