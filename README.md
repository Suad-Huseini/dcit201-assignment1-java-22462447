# dcit201-assignment1-java-22462447
A Java assignment

## a) Student Details
- **Full Name:** Suad Huseini
- **Student ID:** 22462447

## b) Public Repository Link
- **GitHub Repository:** `https://github.com/<suad-huseini>/dcit201-assignment1-java-22462447`

---

## c) How to Run Each Question

From the root of the repository:

```bash
cd Q1-encapsulation
javac *.java
java WalletTest

cd q2-inheritance
javac *.java
java VehicleTest

cd q3-polymorphism
javac *.java
java PayrollTest

cd q4-abstraction
javac *.java
java NotificationTest

Question 1 (WalletTest)
Plaintext
Valid deposit (1500): true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Valid withdraw (300): true
Transfer 500 to w2: true
Withdraw more than balance (5000): false
Withdraw 4200 (within 5000 limit): true
Withdraw 100 (breaks 5000 daily limit): false
Change PIN (1234 -> 5678): true
Withdraw with new PIN (100): false
Caught invalid phone number: Phone number must be 10 digits starting with 0.
--- Final Wallets ---
Ama Mensah (024****567): GHS 2500.00
Kwame Boateng (020****543): GHS 500.00

question 2
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
20 km Fare: GHS 19.00

Reg: GW-4411-23 | Capacity: 4 | A/C: Yes
20 km Fare: GHS 42.00

Reg: AS-9012-22 | Capacity: 45 | Company: STC
20 km Fare: GHS 50.00

Reg: GT-7788-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
20 km Fare: GHS 82.50
 question 3
 [STF003] Yaw Darko | Role: Commission | Pay: GHS 2750.00
[STF004] Akua Serwaa | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 12825.00
10% Bonus for Kofi Mensah: GHS 450.00
15% Bonus for Kofi Mensah: GHS 675.00

Kofi Mensah (Salaried) is on a fixed amount of GHS 4500.00.
Efua Owusu (Hourly) worked 170.0 hours.
Yaw Darko (Commission) sold GHS 15000.00.
Akua Serwaa (Intern) is on a fixed amount of GHS 1200.00.

question4
[SMS] To: 0241112233 | Msg: "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." | Cost: GHS 0.10
[SMS] Failed: invalid recipient '12345'
[Email] To: student@ug.edu.gh | Msg: "Welcome to the semester!" | Cost: GHS 0.00
[Push] To: tok_device_98765 | Msg: "Your lecture starts in 15 minu..." | Cost: GHS 0.00
Total valid notification cost: GHS 0.10

--- Scheduling ---
SMS scheduled for 2026-12-28 08:00 to 0241112233
Email scheduled for 2026-12-28 08:00 to student@ug.edu.gh

Question 1: Encapsulation (MoMoWallet)
Why there is no setBalance(): External code should not be able to arbitrarily set or overwrite a wallet's balance. All balance changes must go through controlled methods (deposit(), withdraw(), transfer()) that enforce business rules like positive amounts, sufficient funds, PIN checks, and the daily withdrawal limit.
Why there is no getPin(): A user's PIN is secret authentication data. Exposing a getter for it would let external classes read or leak the PIN.
What could go wrong if balance were public: Any outside class could directly assign a negative balance, add money without a deposit, bypass PIN verification or DAILY_LIMIT, or modify balance without incrementing transactionCount.
Question 2: Inheritance (Vehicle Hierarchy)
Plaintext
          Vehicle
        /    |     \
   Trotro  Taxi  IntercityBus
                       |
                    VipBus
Overriding getRegistrationNumber() in Taxi: If you try to override getRegistrationNumber() in Taxi, the Java compiler throws an error similar to:
Plaintext
Taxi.java: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
This happens because getRegistrationNumber() is declared final in Vehicle, which forbids subclasses from overriding it.
Question 3: Polymorphism (Employee and Payroll)
Compile-time polymorphism (method overloading): Seen in Payroll, which has two overloaded calculateBonus methods—calculateBonus(Employee e) (10% of pay) and calculateBonus(Employee e, double percent) (custom percentage). The compiler chooses which method to call based on the arguments passed at compile time.
Run-time polymorphism (method overriding / dynamic dispatch): Seen when iterating over an Employee[] array and calling calculatePay(), getRole(), or toString(). Even though the array reference type is Employee, Java resolves overridden methods at run time based on the actual object stored in the array (such as HourlyEmployee, CommissionEmployee, or Intern). Because Employee.toString() calls getRole() and calculatePay() dynamically rather than reading raw fields directly, each subclass prints its own role and pay.

Question 4: Abstraction (Notification and Schedulable)
Trying new Notification(...) in main: Attempting to instantiate Notification directly causes a compile-time error because Notification is declared abstract (for example: Notification is abstract; cannot be instantiated). Abstract classes cannot be instantiated directly; you must instantiate a concrete subclass such as SmsNotification, EmailNotification, or PushNotification.
Why Notification is an abstract class while Schedulable is an interface: Notification is an abstract class because all notifications share common state (recipient and message), constructor/getter logic, and the shared template method send(), while requiring subclasses to define channel-specific details (getChannel(), isValidRecipient(), getCost()). Schedulable is an interface because scheduling (schedule(String dateTime)) is an optional capability that only certain notification types (SmsNotification and EmailNotification) implement, rather than something every notification or PushNotification has.



AI usage message
**AI Usage Declaration**

I used ChatGPT (OpenAI)  and gemini as an AI assistance tool during this assignment to clarify object-oriented programming concepts, understand Java syntax, troubleshoot coding errors, and improve my understanding of encapsulation, inheritance, polymorphism, and abstraction. I reviewed and tested the code and used the assistance as a learning aid while completing the assignment.