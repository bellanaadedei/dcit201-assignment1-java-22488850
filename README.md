# dcit201-assignment1-java-22488850
# DCIT 201: Assignment 1 (Java)

**Name:** Isabella Naa Dedei Godson-Amamoo  
**Student ID:** 22488850  
**Repository:** https://github.com/bellanaadedei/dcit201-assignment1-java-22488850

## Question 1: Encapsulation

### How to run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```text
Deposits
Deposit 1500 to Fred: true
Deposit -50 to Fred : false
Deposit 0 to Fred : false
Deposit 10000 to Bella: true

Withdrawals
Withdraw 100 with wrong PIN : false
Withdraw 300 with correct PIN: true
Fred's balance: 1200.0
Withdraw 2000 (more than balance): false
Withdraw -10 : false

Transfers
Fred sends 200 to bella: true
Fred sends 50 to null : false
Fred sends 50 to herself : false
Fred sends 50 with wrong PIN : false

Daily limit (GHS 5000.0)
Withdraw 4000 from Bella: true
Withdraw 1500 from Bella : false
Bella still has enough money: balance = 6200.0
Withdraw 1000 from bella : true
Withdraw 1 more from bella : false

PIN change
Change PIN with wrong old PIN : false
Change PIN to 'abc' : false
Change PIN 1234 -> 5555: true
Withdraw 10 with old PIN : false
Withdraw 10 with new PIN: true

Invalid wallets
Caught: Phone number must be 10 digits starting with 0.  [phone=12345, pin=1234]
Caught: Phone number must be 10 digits starting with 0.  [phone=1241234567, pin=1234]
Caught: Phone number must be 10 digits starting with 0.  [phone=02412345ab, pin=1234]
Caught: PIN must be exactly 4 digits.  [phone=0241234567, pin=12]
Caught: PIN must be exactly 4 digits.  [phone=0241234567, pin=12ab]

Final state
Fred Safo (024****567): GHS 990.00  | transactions: 4
Bella Naa (055****543): GHS 5200.00  | transactions: 4
```

### Answer

**Why there is no `setBalance()`:** the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules first. A setter would let any code set any balance, skipping the PIN check, the daily limit and the transaction count.

**Why there is no `getPin()`:** the PIN is a secret. Other code never needs to read it, only to supply a guess that the wallet checks itself. A getter would let anyone read the PIN and use it to withdraw money.

**If `balance` were public:** any class could write `wallet.balance = 1000000;` or make it negative. Money could appear or disappear with no checks and no record, so the balance could not be trusted.

## Question 2: Inheritance

### How to run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```text
Fares for a 20.0 km trip
Vehicle
  Reg: GR-1234-24 | Capacity: 15
  Fare: GHS 35.00
Trotro
  Reg: GT-5678-23 | Capacity: 15 | Route: Madina - Circle
  Fare: GHS 19.00
Taxi
  Reg: GW-4321-24 | Capacity: 4 | A/C: Yes
  Fare: GHS 42.00
Taxi
  Reg: GE-1111-22 | Capacity: 4 | A/C: No
  Fare: GHS 35.00
IntercityBus
  Reg: AS-9090-23 | Capacity: 60 | Company: OA Travel
  Fare: GHS 50.00
VipBus
  Reg: GN-2468-24 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare: GHS 75.00
```

### Answer

**Class hierarchy**

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Trying to override `getRegistrationNumber()` in `Taxi`** gives this compiler error:

```text
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may replace it. This guarantees that every vehicle reports its registration number in the same way.

## Question 3: Polymorphism

### How to run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```text
Staff
[S001] Akosua Owusu - Salaried - GHS 4500.00
[H001] Yaw Darko - Hourly - GHS 3800.00
[H002] Efua Sarpong - Hourly - GHS 2400.00
[C001] Nana Adjei - Commission - GHS 4500.00
[I001] Kwame Asante - Intern - GHS 1200.00

Total payroll: GHS 16400.00

Bonus for Nana Adjei 
Default bonus (10%): GHS 450.00
Bonus at 15%:        GHS 675.00

describe()
Akosua Owusu is on a fixed amount.
Yaw Darko worked 180.0 hours.
Efua Sarpong worked 120.0 hours.
Nana Adjei sold GHS 50000.00.
Kwame Asante is on a fixed amount.
```

### Answer

**Compile-time polymorphism** is the overloading in `Payroll`: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` share a name, and the compiler picks one from the arguments.

**Run-time polymorphism** is the overriding of `calculatePay()` and `getRole()` in the subclasses. It is used when `toString()`, `totalPayroll()` and the loop in `PayrollTest` work on `Employee` references.

**Why each employee shows the correct role:** the array type only controls which methods may be called. Each element is still an object of its own class, and Java chooses the overridden method at run time from that actual class. So `getRole()` inside `toString()` returns "Hourly" for an `HourlyEmployee`, "Intern" for an `Intern`, and so on.

## Question 4: Abstraction

### How to run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```text
Long SMS length: 231 characters

sendAll
SMS to 0241234567: "Lecture moved to LT2." (cost: GHS 0.05)
SMS to 0241234567: "Dear students, the end of seme..." (cost: GHS 0.10)
FAILED: invalid recipient '12345' for SMS
Email to ama@st.ug.edu.gh: "Your assignment has been grade..." (cost: GHS 0.00)
FAILED: invalid recipient 'no-at-sign.com' for Email
Push to tok_abcdef123456: "New notice on the portal." (cost: GHS 0.00)
FAILED: invalid recipient 'tok_short' for Push

Total cost of valid notifications: GHS 0.15

scheduleAll
SMS to 0241234567 scheduled for 2026-12-21 08:00
SMS to 0241234567 scheduled for 2026-12-21 08:00
Email to ama@st.ug.edu.gh scheduled for 2026-12-21 08:00
Scheduled 3 notifications (push notifications are not schedulable).
```

### Answer

**Trying `new Notification(...)` in `main`** gives this compiler error:

```text
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract: `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies, so a plain `Notification` would be incomplete. Only a subclass that implements them can be created.

**Why `Notification` is an abstract class:** all notifications share state (`recipient`, `message`) and code (the getters and the `final send()` method), and an abstract class can hold both.

**Why `Schedulable` is an interface:** it describes an extra ability that only some notifications have. SMS and email implement it, push does not. A class can extend only one class but can implement interfaces in addition to it.

## AI usage statement
Yes I used AI to help me find the errors in my code when i tried to debug the code and it was not working.
