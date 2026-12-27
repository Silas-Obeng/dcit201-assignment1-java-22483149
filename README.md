# DCIT 201 Assignment 1 - Silas Obeng, 22483149
## Question 2: Inheritance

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

This happens because the method is final in Vehicle, so subclasses are not allowed to override it.

## Question 3: Polymorphism

Compile-time polymorphism: the two calculateBonus methods in Payroll. They share a name but take different parameters, and Java chooses one when compiling.

Run-time polymorphism: calculatePay() and getRole() are overridden in the subclasses, and Java chooses the version while the program runs.

Each employee prints the correct role although the array is Employee[] because Java uses the object's real class, not the array type. So toString() calls that class's getRole() and calculatePay().