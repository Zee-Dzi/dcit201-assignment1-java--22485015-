# dcit201-assignment1-java--22485015-
DCIT 201 Assignment1 - java

Name: Zelda Dzifa Sefordzi

Student ID: 22485015

Repository link: https://github.com/Zee-Dzi/dcit201-assignment1-java--22485015-.git

Running each question
To run a question, open the terminal first.

For question 1,
1. Type "cd q1-encapsulation" in the terminal.
2. Then, type "javac *.java" to compile the code.
3. Lastly, type "java WalletTest" to run the test class.

For question 2,
1. Type "cd q2-inheritance" in the terminal.
2. Then, type "javac *.java" to compile the code.
3. Lastly, type "java VehicleTest" to run the test class.

For question 3,
1. Type "cd q3-polymorphism" in the terminal.
2. Then, type "javac *.java" to compile the code.
3. Lastly, type "java PayrollTest" to run the test class.

For question 4,
1. Type "cd q4-abstraction" in the terminal.
2. Then, type "javac *.java" to compile the code.
3. Lastly, type "java NotificationTest" to run the test class.

Question 1 output

```
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Good withdrawal: true
Transfer: true
More than balance: false
Over daily limit: false
PIN change: true
Caught: Phone must be 10 digits and start with 0
Jane Smith (024****567): GHS 7200.00
Anne Walker (020****543): GHS 300.00
```

Question 2 output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

Question 3 output

```
E001 | Joan Anderson | Salaried | GHS 4000.00
H002 | Yvonne Mills | Hourly | GHS 3500.00
C003 | Amanda Chen | Commission | GHS 2500.00
I004 | Sandra Jones | Intern | GHS 1200.00
Total payroll: GHS 11200.00
10% bonus: GHS 400.00
15% bonus: GHS 600.00
Joan Anderson is on a fixed amount
Yvonne Mills worked 170.0 hours
Amanda Chen sold GHS 20000.0
Sandra Jones is on a fixed amount
```

Question 4 output

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to student@example.com: Your timetable is ready. (GHS 0.00)
Push to tok_abc12345: New notice posted. (GHS 0.00)
FAILED: invalid SMS recipient 12345
SMS to 0209876543: Reminder. Reminder. Reminder. ... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to student@example.com scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

Question 1
There is no setBalance() because the balance should change only from deposit, withdraw and transfer, which check the rules. There's no getPin() because the PIN is hidden, and the wallet can check the PIN without showing it. If balance was public, it could easily be set to a negative amount and the PIN, daily limit and transaction count will be bypassed.

Question 2
Vehicle
   -> Trotro
    ->Taxi
    ->IntercityBus
       -> VipBus

```
      Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error 
```
A subclass cannot replace a final method. Therefore all objects of vehicle return the same registration number.

Question 3
The two overloaded calculateBonus methods show compile-time polymorphism.

The overriding of calculatePay() and getRole(), called through Employee references in toString() and totalPayroll() show run-time polymorphism.

Java chooses the overridden method from the actual object while the program runs, not from the array type, which is why each employee prints the correct role.

Question 4
```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
```
An abstract class contains only methods without a body which means objects cannot be created from it.

Notification is an abstract class because all channels share fields, a constructor, getters and send(), but each must supply its own channel, validation and cost. Schedulable is an interface because it describes an extra ability that only SMS and email have.

I used an AI tool to learn about and correct the errors I obtained when compiling my codes.