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