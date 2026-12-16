╔══════════════════════════════════════════════════════════╗
║      AIRLINE BOOKING & MANAGEMENT SYSTEM                 ║
║      Iqra University  |  OOP Lab Session 07              ║
║      Group: Eraj Pasha, Muhammad Ashtar, Muhammad Hasnain║
╚══════════════════════════════════════════════════════════╝

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROJECT STRUCTURE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
AirlineBookingSystem/
└── src/
    ├── model/
    │   ├── Person.java          (Abstract class – Abstraction)
    │   ├── Passenger.java       (extends Person – Inheritance)
    │   ├── Flight.java          (Model class – Encapsulation)
    │   ├── Seat.java            (Model class)
    │   └── Ticket.java          (Aggregates Passenger+Flight+Seat)
    ├── payment/
    │   ├── Payment.java         (Interface – Polymorphism)
    │   ├── Cash_Payment.java    (implements Payment)
    │   ├── Online_Payment.java  (implements Payment)
    │   └── Card_Payment.java    (implements Payment)
    ├── exception/
    │   └── InvalidSeatException.java  (Custom checked exception)
    └── gui/
        └── MainApp.java         (JavaFX GUI – Main Application)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PREREQUISITES
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
1. Java 17 or above (JDK)
   Download: https://adoptium.net/

2. JavaFX SDK (separate download required for Java 11+)
   Download: https://gluonhq.com/products/javafx/
   Extract to a folder, e.g., C:\javafx-sdk-21\

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
HOW TO COMPILE & RUN (Terminal / Command Prompt)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Step 1: Open terminal inside the AirlineBookingSystem/ folder

Step 2: Compile all Java files
  On Windows:
    javac --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml -d out -sourcepath src src/gui/MainApp.java src/model/*.java src/payment/*.java src/exception/*.java

  On Mac/Linux:
    javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -d out -sourcepath src src/gui/MainApp.java src/model/*.java src/payment/*.java src/exception/*.java

Step 3: Run the application
  On Windows:
    java --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml -cp out gui.MainApp

  On Mac/Linux:
    java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -cp out gui.MainApp

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
HOW TO RUN IN INTELLIJ IDEA (Easiest Method)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
1. Open IntelliJ IDEA
2. File → Open → Select the AirlineBookingSystem/ folder
3. File → Project Structure → Libraries → Add JavaFX lib folder
4. Run → Edit Configurations → VM Options, add:
   --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml
5. Right-click MainApp.java → Run 'MainApp.main()'

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
OOP CONCEPTS DEMONSTRATED
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ Encapsulation  – All fields in Flight, Passenger, Seat, Ticket
                    are private with getters/setters
✅ Inheritance    – Passenger extends abstract class Person
✅ Polymorphism   – Payment interface implemented by 3 classes;
                    each has its own pay() method
✅ Abstraction    – abstract Person class with abstract displayInfo()
                  – Payment interface defines contract without impl
✅ Custom Exception – InvalidSeatException (checked exception)
✅ Serializable   – All model classes implement Serializable
✅ JavaFX GUI     – Event-driven desktop interface
✅ Session History – StringBuilder-based booking log

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
HOW TO USE THE APPLICATION
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
1. Enter passenger name, CNIC/Passport, and age
2. Select a flight from the dropdown (8 sample flights loaded)
3. Choose flight class (Economy / Business / First Class)
4. Select seat preference (Window / Middle / Aisle)
5. Choose payment method
   - Cash: no extra info needed
   - Online: enter JazzCash/EasyPaisa number
   - Card: enter card number
6. Click "BOOK TICKET"
7. The boarding pass appears in the right panel
8. All bookings appear in the Session History at the bottom
9. Click "CLEAR" to reset the form for a new booking
