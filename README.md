# DCIT 201 Assignment 1

Name: Silas Obeng
Student ID: 22483149
Repository: https://github.com/Silas-Obeng/dcit201-assignment1-java-22483149

## Question 1: Encapsulation

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Kofi withdraws more than balance: false
Ama breaks daily limit: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

There is no setBalance() because the balance must only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret. If balance were public, any code could set it to any amount, even a negative one, and skip the PIN, the daily limit and the transaction count.

## Question 2: Inheritance

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

Hierarchy:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error when overriding getRegistrationNumber() in Taxi:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

The method is final in Vehicle, so subclasses are not allowed to override it.

## Question 3: Polymorphism

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Ama Mensah | Salaried | GHS 4000.00
S002 | Kofi Boateng | Hourly | GHS 3500.00
S003 | Efua Owusu | Commission | GHS 2500.00
S004 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Efua Owusu sold GHS 20000.0
Yaw Asante is on a fixed amount
```

Compile-time polymorphism: the two calculateBonus methods in Payroll. They share a name but take different parameters, and Java chooses one when compiling.

Run-time polymorphism: calculatePay() and getRole() are overridden in the subclasses, and Java chooses the version while the program runs.

Each employee prints the correct role although the array is Employee[] because Java uses the object's real class, not the array type.

## Question 4: Abstraction

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures resume on Monday. | GHS 0.05
SMS to 0209876543: Dear student, the end of semes... | GHS 0.10
Email to ama@st.ug.edu.gh: Your course registration is no... | GHS 0.00
Push to tok_abc12345: New grades posted. | GHS 0.00
Failed: invalid SMS recipient 12345
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

Compiler error from new Notification(...):

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
```

An abstract class is incomplete, so no object can be made from it. Notification is an abstract class because all channels share fields and the send() method. Schedulable is an interface because it is only an ability that some notifications have (SMS and email, but not push).

## AI statement

I used Claude (an AI tool by Anthropic). It wrote the Java code and test programs and drafted the written answers in this README. It also guided me through Git, GitHub, VS Code and fixing errors. I typed or pasted the code, ran the programs and pushed the work to GitHub.