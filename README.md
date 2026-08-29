# 🏦 Core Java Banking System

A console-based Banking System developed using **Core Java**.  
The application allows users to create and manage bank accounts, perform deposits and withdrawals, transfer money between accounts, view transaction history, and persist account data using file storage.

---

## ✨ Features

- 🏦 Create new bank accounts
- 💰 Deposit money
- 💸 Withdraw money
- 💳 Transfer money between accounts
- 💵 Check account balance
- 👥 View all accounts
- 📜 View transaction history
- 🗑️ Delete/close an account
- 💾 Store account data using file storage
- 🔐 Custom exception handling
- ⚠️ Input and transaction validation
- 🧾 Transaction tracking
- 🖥️ Console-based user interface

---

## 🛠️ Technologies Used

- ☕ Java
- 🧱 Object-Oriented Programming
- 📦 Java Collections
- 🗺️ HashMap
- 📋 List
- ⚠️ Custom Exceptions
- 💾 File Handling
- 📄 Serialization / File Storage
- 🖥️ Java Console / Scanner
- 🧵 StringBuilder
- 🔄 Switch-Case
- 🧹 Exception Handling

---

## 🏗️ Application Architecture

```text
                    🖥️ Console User
                          │
                          ▼
                     📄 App.java
                          │
                          ▼
                ⚙️ BankingService
                          │
          ┌───────────────┼────────────────┐
          │               │                │
          ▼               ▼                ▼
      🏦 Account      📜 Transaction    ⚠️ Exceptions
          │               │
          └───────────────┘
                  │
                  ▼
           💾 FileStorageUtil
                  │
                  ▼
            📄 accounts.dat
```

---

## 🔄 Banking Operations

The application provides the following banking operations:

```text
🏦 Banking System
│
├── 1️⃣ Create New Account
│
├── 2️⃣ Deposit Amount
│
├── 3️⃣ Withdraw Amount
│
├── 4️⃣ Check Balance
│
├── 5️⃣ Get All Accounts
│
├── 6️⃣ Transaction History
│
├── 7️⃣ Amount Transaction
│
├── 8️⃣ Account Deletion
│
└── 9️⃣ Exit
```

---

## 🏦 Account Management

### ➕ Create Account

A new account is created using:

- Account Number
- Customer Name
- Opening Balance

The application validates:

- ❌ Duplicate account numbers
- ❌ Invalid opening balance

A transaction is also recorded when an account is created.

```text
👤 Customer
    ↓
🏦 Account Number
    ↓
💰 Opening Balance
    ↓
✅ Account Created
    ↓
📜 ACCOUNT_CREATED Transaction
```

---

## 💰 Deposit

Users can deposit money into an existing account.

The application:

1. 🔎 Checks whether the account exists
2. ✅ Validates the deposit amount
3. 💰 Updates the account balance
4. 📜 Creates a deposit transaction

```text
Account Balance
      +
Deposit Amount
      ↓
Updated Balance
```

---

## 💸 Withdraw

Users can withdraw money from an existing account.

The application checks:

- 🔎 Whether the account exists
- 💰 Whether the amount is valid
- 💵 Whether sufficient balance is available

```text
Current Balance
      -
Withdraw Amount
      ↓
Remaining Balance
```

If the account does not have enough balance, an `InsufficientBalanceException` is thrown.

---

## 💳 Amount Transfer

The application supports transferring money from one account to another.

```text
👤 Sender Account
       │
       │ 💰 Amount
       ▼
   🏦 Transfer
       │
       ▼
👤 Receiver Account
```

During a transfer:

- 🔎 Sender account is validated
- 🔎 Receiver account is validated
- 💰 Transfer amount is validated
- 💸 Amount is deducted from sender
- 💰 Amount is added to receiver
- 📜 Sender transaction is recorded
- 📜 Receiver transaction is recorded

Two transaction types are used:

- 📤 `AMOUNT_SENT`
- 📥 `AMOUNT_RECEIVED`

---

## 📜 Transaction History

Each account maintains a list of transactions.

Transaction records are created for operations such as:

- 🏦 Account creation
- 💰 Deposits
- 💸 Withdrawals
- 📤 Amount sent
- 📥 Amount received

Users can enter an account number to view its transaction history.

---

## 💵 Check Balance

Users can check:

- 🏦 Account Number
- 👤 Customer Name
- 💰 Current Balance

Example:

```text
========== ACCOUNT DETAILS ==========

Account Number : 1001
Customer Name  : Vardhan
Current Balance: 5000.0

=====================================
```

---

## 👥 Get All Accounts

The application also provides an operation to display all existing accounts.

This operation is intended as an administrative operation.

If there are no accounts, a `NoAccountFoundException` is thrown.

---

## 🗑️ Account Deletion

An account can be closed only when its balance is `0`.

```text
Account Exists?
      │
      ├── ❌ No → NoAccountFoundException
      │
      └── ✅ Yes
            │
            ▼
       Balance == 0?
            │
       ┌────┴────┐
       │         │
      ❌         ✅
       │         │
       ▼         ▼
 Exception    Account
              Removed
```

This prevents an account containing money from being deleted.

---

## ⚠️ Exception Handling

The application uses custom exceptions to handle different banking errors.

### Custom Exceptions

```text
exceptions/
│
├── AccountExistedException.java
├── InsufficientBalanceException.java
├── InternalServerException.java
├── InvalidAmountException.java
└── NoAccountFoundException.java
```

### Exception Scenarios

| Exception | Purpose |
|---|---|
| `AccountExistedException` | Prevents duplicate account creation |
| `InsufficientBalanceException` | Handles insufficient account balance |
| `InvalidAmountException` | Handles invalid deposit, withdrawal, or transfer amounts |
| `NoAccountFoundException` | Handles requests for accounts that don't exist |
| `InternalServerException` | Used when an account with a non-zero balance is attempted to be deleted |

---

## 💾 Data Persistence

The application uses `FileStorageUtil` to load and save account information.

Account data is stored in:

```text
accounts.dat
```

### Application Startup

```text
Application Starts
       ↓
BankingService Created
       ↓
Load Accounts
       ↓
FileStorageUtil.loadAccounts()
       ↓
Accounts Available
```

### Application Exit

When the user selects option `9`:

```text
Exit Selected
     ↓
Save Accounts
     ↓
FileStorageUtil.saveAccounts()
     ↓
accounts.dat
```

This allows account information to persist between application runs.

---

## 📂 Project Structure

```text
Core-Java-Banking-System/
│
├── 📁 .vscode/
│
├── 📁 bin/
│
├── 📁 lib/
│
├── 📁 src/
│   │
│   ├── 📁 exceptions/
│   │   ├── AccountExistedException.java
│   │   ├── InsufficientBalanceException.java
│   │   ├── InternalServerException.java
│   │   ├── InvalidAmountException.java
│   │   └── NoAccountFoundException.java
│   │
│   ├── 📁 model/
│   │   ├── Account.java
│   │   ├── Transaction.java
│   │   └── TransactionType.java
│   │
│   ├── 📁 service/
│   │   └── BankingService.java
│   │
│   ├── 📁 utils/
│   │   └── FileStorageUtil.java
│   │
│   └── 📄 App.java
│
├── 📄 accounts.dat
└── 📄 README.md
```

---

## 🧩 Core Components

### 📄 App.java

`App.java` acts as the entry point of the application.

Responsibilities include:

- 🖥️ Displaying the banking menu
- ⌨️ Reading user input
- 🔀 Selecting banking operations
- 📞 Calling `BankingService`
- ⚠️ Handling custom exceptions
- 💾 Saving accounts when exiting

---

### ⚙️ BankingService.java

`BankingService` contains the main banking business logic.

Responsibilities include:

- 🏦 Account creation
- 💰 Deposits
- 💸 Withdrawals
- 💳 Money transfers
- 💵 Balance checking
- 👥 Account listing
- 📜 Transaction history
- 🗑️ Account removal
- 💾 Account persistence

---

### 🏦 Account.java

The `Account` model represents a bank account.

It contains account-related information such as:

- Account number
- Customer name
- Balance
- Transactions

---

### 📜 Transaction.java

Represents an individual banking transaction.

Transactions store information such as:

- Transaction ID
- Transaction type
- Transaction amount
- Updated balance

---

### 🔖 TransactionType.java

Defines the different types of transactions performed by the application.

Examples include:

```text
ACCOUNT_CREATED
DEPOSIT
WITHDRAW
AMOUNT_SENT
AMOUNT_RECEIVED
```

---

### 💾 FileStorageUtil.java

Responsible for:

- 📥 Loading stored accounts
- 📤 Saving accounts
- 💾 Maintaining account data using file storage

---

## 🧠 Java Concepts Demonstrated

This project demonstrates several important Core Java concepts:

### ☕ Object-Oriented Programming

- Classes and objects
- Encapsulation
- Constructors
- Methods
- Object relationships

### 📦 Collections

The banking service uses a `Map` to maintain accounts.

```java
private final Map<Long, Account> accounts;
```

Accounts are accessed using their account number.

### 📋 Lists

Transaction history is maintained using a `List<Transaction>`.

### ⚠️ Exception Handling

The application uses custom exceptions and `try-catch` handling to manage invalid operations.

### 🔀 Control Flow

The console application uses:

- `while`
- `switch-case`
- `if-else`

### 📝 StringBuilder

`StringBuilder` is used to construct the console banking menu and account details.

### 💾 File Handling

Account information is loaded and saved using file storage.

### 🔢 Enum

`TransactionType` is used to represent different transaction types.

---

## ▶️ How to Run

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/Vardhan-vendi/Core-Java-Banking-System.git
```

### 2️⃣ Open the Project

Open the project in:

- 💻 VS Code
- 🧠 IntelliJ IDEA
- 🟦 Eclipse

### 3️⃣ Compile and Run

Run:

```text
src/App.java
```

The application will start with the banking menu.

---

## 🖥️ Sample Menu

```text
========== WELCOME TO CONSOLE BANKING SERVICE ==========

1. CREATE NEW ACCOUNT
2. DEPOSIT AMOUNT
3. WITHDRAW AMOUNT
4. CHECK BALANCE
5. GET ALL ACCOUNTS
6. TRANSACTION HISTORY
7. AMOUNT TRANSACTIONS
8. ACCOUNT DELETION
9. EXIT

CHOOSE ANY ONE SERVICE:
```

---

## 🔄 Example Banking Flow

```text
🏦 Create Account
       ↓
💰 Deposit Money
       ↓
💵 Check Balance
       ↓
💸 Withdraw Money
       ↓
💳 Transfer Money
       ↓
📜 View Transaction History
       ↓
🗑️ Close Account
       ↓
💾 Save Data
       ↓
🚪 Exit
```

---

## 🎯 Project Goals

The main goals of this project are:

- ☕ Practice Core Java
- 🧱 Apply Object-Oriented Programming
- ⚙️ Separate application logic using classes
- ⚠️ Implement custom exception handling
- 💾 Practice file-based data persistence
- 📦 Work with Java Collections
- 🏦 Build a real-world banking use case
- 🧠 Improve problem-solving and programming logic

---

## 🚀 Future Improvements

Possible future improvements include:

- 🔐 User authentication
- 👤 Separate customer and admin roles
- 🔑 PIN/password-based account security
- 💳 Account types such as Savings and Current
- 📊 Improved transaction reports
- 🗄️ Database integration using MySQL
- 🌐 Convert the console application into a REST API
- 🖥️ Build a GUI application
- 🧪 Add unit testing with JUnit
- 📋 Add input validation for customer names and account numbers
- 📅 Add transaction timestamps

---

## 🧠 What I Learned

Through this project, I practiced:

- ☕ Core Java programming
- 🧱 Object-Oriented Programming
- 📦 Java Collections
- 🗺️ Map and List
- ⚠️ Custom Exception Handling
- 💾 File Storage
- 🔄 Control Flow
- 🔀 Switch-Case
- 📝 StringBuilder
- 🔖 Enum
- 🏗️ Separating model, service, utility, and exception packages
- 🧠 Designing business logic for a real-world application

---

## 👨‍💻 Author

### Vardhan Vendi

🎓 **MCA Candidate**

💻 **Aspiring Software Developer**

🚀 **Java | MERN Stack | Python | Machine Learning**

### 🔗 Connect With Me

- 🐙 **GitHub:** https://github.com/Vardhan-vendi
  

---

⭐ **If you found this project useful, consider giving it a star!**
