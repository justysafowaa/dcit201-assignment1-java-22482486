# DCIT 201 Assignment 1 – Object-Oriented Programming in Java

## a) Student Details
- Name: Justina Safowaa
- Student ID: 22482486

## b) Public Repository
- GitHub URL: https://github.com/justysafowaa/dcit201-assignment1-java-22482486

## c) How to Run Each Question
Run from the repository root (no `package` statements; `.gitignore` ignores `*.class`):
- **Q1:** `cd q1-encapsulation && javac *.java && java WalletTest`
- **Q2:** `cd q2-inheritance && javac *.java && java VehicleTest`
- **Q3:** `cd q3-polymorphism && javac *.java && java PayrollTest`
- **Q4:** `cd q4-abstraction && javac *.java && java NotificationTest`

## d) Program Output
### Question 1 (`WalletTest`)
```text
Owner: Safowaa Justina
Phone: 0241234567
Initial balance: 0.0
Withdraw 50 at 0 balance: false
Balance after deposit: 7000.0
Withdraw 4000: true
Withdrawn today: 4000.0
Withdraw 2000 (should fail limit): false
Final balance: 3000.0

```

### Question 2 (`VehicleTest`)
```text
Trotro (GR-1024-24) fare: 17.0
Taxi (GW-8841-23) fare: 25.0
IntercityBus (GT-5510-24) fare: 22.0
VipBus (GT-9901-25) fare: 33.0

```

### Question 3 (`PayrollTest`)
```text
Staff ID: 101, Name: Kwame Mensah, Role: Salaried, Pay: 4500.0
  Kwame Mensah is on a fixed amount.
  Default bonus (10%): 450.0
  Custom bonus (15%): 675.0
Staff ID: 102, Name: Ama Boateng, Role: Hourly, Pay: 9125.0
  Ama Boateng worked 175.0 hours.
  Default bonus (10%): 912.5
  Custom bonus (15%): 1368.75
Staff ID: 103, Name: Kojo Owusu, Role: Commission, Pay: 2750.0
  Kojo Owusu sold GHS 15000.0.
  Default bonus (10%): 275.0
  Custom bonus (15%): 412.5
Staff ID: 104, Name: Esi Appiah, Role: Intern, Pay: 1200.0
  Esi Appiah is on a fixed amount.
  Default bonus (10%): 120.0
  Custom bonus (15%): 180.0
Total Payroll: 17575.0
```

### Question 4 (`NotificationTest`)
```text
[SMS] To: 0244123456 | Message: "Dear students, please note tha..." | Cost: GHS 0.10
[SMS] Failed to send to '12345': invalid recipient.
[Email] To: student@ug.edu.gh | Message: "Registration deadline is Frida..." | Cost: GHS 0.00
[Push] To: tok_98a7b6c5d4e3 | Message: "New lecture slides uploaded fo..." | Cost: GHS 0.00
Total Cost: GHS 0.10
--- Scheduling ---
SMS scheduled for 0244123456 at 2026-12-28 08:00
Email scheduled for student@ug.edu.gh at 2026-12-28 08:00
```

## e) Answers to "In your README" Questions
### Question 1 (Encapsulation)
- **Why there is no `setBalance()`:** Balance changes must go through controlled operations (`deposit` and `withdraw`) so validation rules—such as positive amounts, non-negative balances, PIN verification, and the daily withdrawal limit (`DAILY_LIMIT = 5000.0`)—are always enforced. A direct setter would let callers bypass those rules and corrupt wallet state.
- **Why there is no `getPin()`:** Exposing a getter would leak sensitive authentication data to any caller in the program, defeating PIN protection. Verification should happen internally inside the wallet (for example, checking a PIN attempt during withdrawal) rather than handing out the stored PIN.
- **What could go wrong if `balance` were `public`:**
  - Any class could set `balance` to a negative number (e.g., `-500.0`) or arbitrarily inflate/drain funds without a deposit or withdrawal.
  - Daily withdrawal limits and zero-balance checks could be bypassed completely.
  - Accounting and debugging would break because funds could change anywhere in the codebase with no audit trail or rule enforcement.

### Question 2 (Inheritance)
- Class hierarchy diagram:
```text
Vehicle
  Trotro
  Taxi
  IntercityBus
  VipBus
```
- Compiler error from overriding `getRegistrationNumber()` in `Taxi`:
```text
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
- Explanation: getRegistrationNumber() is marked final in Vehicle, so subclasses cannot change or replace how it works. That protects a vehicle’s registration number from being altered

### Question 3 (Polymorphism)
-- Compile-time polymorphism: Resolved by the compiler at compile time using method signatures (same method name with different parameter lists, such as overloading). In `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` are chosen based on the arguments passed at compile time.
- Run-time polymorphism: Resolved dynamically at runtime based on the actual object type in memory rather than the declared reference type (overriding). When `emp.calculatePay()`, `emp.getRole()`, or `emp.toString()` is called, Java runs the implementation belonging to the concrete subclass (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`).
- Why `Employee[]` prints each subclass's role: Although the array type is `Employee[]`, each slot holds a subclass instance at runtime. Because `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading fields directly, dynamic dispatch invokes each object's overridden methods during the loop.

### Question 4 (Abstraction)
- Compiler error from `new Notification(...)`:
```text
Notification is abstract; cannot be instantiated
```
-  Explanation & design rationale: `Notification` cannot be instantiated directly because it is `abstract` (containing unimplemented `getChannel()`, `isValidRecipient()`, and `getCost()` methods), so Java forces concrete subclasses to complete them; it is an abstract class to share state (`recipient`, `message`), getters, and the `send()` template across all channels as an "is-a" base type, whereas `Schedulable` is an interface representing an optional "can-do" scheduling capability implemented only by `SmsNotification` and `EmailNotification` (not `PushNotification`).

## f) AI Usage Statement
Used AI for Git/GitHub workflow guidance, README formatting, and understanding concepts/compiler errors; wrote and tested the Java code myself.