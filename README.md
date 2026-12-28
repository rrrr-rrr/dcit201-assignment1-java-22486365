# DCIT 201 Assignment 1 — Object-Oriented Programming in Java

## Student Information

- Name: Gyimah Richard
- Student ID: 22486365
- Institution: University of Ghana
- Department: Computer Science
- Academic Year: 2026/2027
- Repository: https://github.com/rrrr-rrr/dcit201-assignment1-java-22486365

## Requirements

Java Development Kit (JDK) 17 or newer.

## Question 1: Encapsulation — Mobile Money Wallet

### How to run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Valid withdrawal: true
Transfer: true
Self transfer: false
Null receiver: false
Insufficient balance: false
Daily limit exceeded: false
Invalid PIN change: false
Valid PIN change: true
Old PIN: false
New PIN: true
Invalid phone number
Wallet 1 transactions: 4
Wallet 2 transactions: 1
Ama Mensah (024****567): GHS 4900.00
Kofi Asare (055****543): GHS 1000.00
```

### Explanation

There is no setBalance() method because the balance should
only be changed through methods such as deposit(),
withdraw() and transfer(). These methods validate
transactions before modifying the balance.

There is no getPin() method because the PIN is confidential
and should not be accessible from outside the class.

If the balance were public, other classes could change it
directly without following the transaction rules. This could
result in unauthorized changes, negative balances and
transactions that bypass the daily withdrawal limit.

## Question 2: Inheritance — Transport Fares

### How to run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
20 km fare: GHS 21.00

Reg: GT-2345-24 | Capacity: 4 | A/C: Yes
20 km fare: GHS 48.00

Reg: AS-3456-24 | Capacity: 45 | Company: Campus Express
20 km fare: GHS 45.00

Reg: GE-4567-24 | Capacity: 35 | Company: VIP Express | Wi-Fi: Yes
20 km fare: GHS 75.00
```

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Compiler Error

An attempt was made to override getRegistrationNumber()
in the Taxi class.

```text
Taxi.java:12: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

### Explanation

The getRegistrationNumber() method is declared final in
the Vehicle class. A final method can be inherited and
called by subclasses but cannot be overridden.

This ensures that all vehicles use the same implementation
of the registration number getter.

The incorrect method was removed after testing.

## Question 3: Polymorphism — Staff Payroll

### How to run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```text
S001 | Ama Mensah | Salaried | GHS 4000.00
S002 | Kofi Asare | Hourly | GHS 4750.00
S003 | Akua Osei | Commission | GHS 2500.00
S004 | Kwame Boateng | Intern | GHS 1200.00
Total payroll: GHS 12450.00
Default bonus: GHS 400.00
Custom bonus (15%): GHS 600.00

Ama Mensah is on a fixed amount.
Kofi Asare worked 180.0 hours.
Akua Osei sold GHS 10000.0.
Kwame Boateng is on a fixed amount.
```

### Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method
overloading in the Payroll class.

The calculateBonus() method has two versions:

- calculateBonus(Employee e)
- calculateBonus(Employee e, double percent)

The compiler determines which method to use based on
the arguments provided.

### Run-time Polymorphism

Run-time polymorphism is demonstrated through method
overriding in the employee subclasses.

The calculatePay() and getRole() methods behave
differently depending on the actual type of employee.

Although the array is declared as Employee[], it contains
objects belonging to different subclasses.

Java determines which implementation of a method to
execute at runtime based on the actual object.

This is why each employee displays the correct role and pay.

## Question 4: Abstraction — Student Notification Service

### How to run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```text
SMS to 0241234567 | Lab starts at 9 AM. | GHS 0.05
Email to student@example.com | Assignment deadline reminder. | GHS 0.00
Push to tok_12345678 | New faculty notice. | GHS 0.00
FAILED: Invalid SMS recipient 1234567890
FAILED: Invalid Email recipient invalid.example
FAILED: Invalid Push recipient tok_123
SMS to 0559876543 | AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | GHS 0.10
Total cost: GHS 0.15

Scheduled notifications:
Scheduled SMS to 0241234567 for 2026-12-29 09:00
Scheduled email to student@example.com for 2026-12-29 09:00
Scheduled SMS to 0559876543 for 2026-12-29 09:00
```

### Compiler Error

An attempt was made to instantiate the Notification
abstract class in a temporary test program.

```text
AbstractTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Test");
                            ^
1 error
```

### Explanation

An abstract class cannot be instantiated directly.
Notification contains abstract methods that must be
implemented by its concrete subclasses.

Notification is an abstract class because all notification
types share common fields, a constructor, getters and
the send() method.

Schedulable is an interface because scheduling is an
optional capability. SMS and email notifications support
scheduling, while push notifications do not.

The temporary test file was removed after testing.

## AI Usage Statement

ChatGPT was used to assist with writing the Java code,
understanding object-oriented programming concepts,
debugging compiler errors, testing the programs and
preparing the README.

I followed the implementation process step by step in
VS Code and compiled and ran each question.