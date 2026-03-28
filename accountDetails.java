package p1;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//  Account linked-list node
class Sll {
    public int branchCode, loanTime;
    public long accountNumber;
    protected long phoneNumber;
    public String customerName, accountType, IFSC, loanType;
    protected String PAN;
    protected double balance, loanAmount;
    protected int PIN;
    Sll next;
}


//  Transaction Stack

class TxnNode {
    long accNo;
    String type;
    double amount;
    double balance;
    TxnNode next;

    TxnNode(long accNo, String type, double amount, double balance) {
        this.accNo   = accNo;
        this.type    = type;
        this.amount  = amount;
        this.balance = balance;
        this.next    = null;
    }
}

class TransactionStack {
    private TxnNode top = null;


    void push(long accNo, String type, double amount, double balance) {
        TxnNode node = new TxnNode(accNo, type, amount, balance);
        node.next = top;
        top = node;
    }

    void displayForAccount(long accNo) {
        if (top == null) {
            System.out.println("No transactions recorded.");
            return;
        }
        TxnNode current = top;
        boolean found = false;
        int sno = 1;
        System.out.println("-------- Transaction History (Latest First) --------");
        while (current != null) {
            if (current.accNo == accNo) {
                System.out.println(sno + ". Type: " + current.type
                        + " | Amount: " + current.amount
                        + " | Balance After: " + current.balance);
                found = true;
                sno++;
            }
            current = current.next;
        }
        if (!found) {
            System.out.println("No transactions found for this account.");
        }
        System.out.println("----------------------------------------------------");
    }


    void saveToFile() {
        // Count nodes
        int count = 0;
        TxnNode cur = top;
        while (cur != null) { count++; cur = cur.next; }

        // Collect into array
        TxnNode[] arr = new TxnNode[count];
        cur = top;
        for (int i = 0; i < count; i++) { arr[i] = cur; cur = cur.next; }

        try {
            FileWriter fw = new FileWriter("Transactions.txt");
            // Write oldest first (reverse of stack order)
            for (int i = count - 1; i >= 0; i--) {
                fw.write(arr[i].accNo + "," + arr[i].type + ","
                        + arr[i].amount + "," + arr[i].balance + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving transactions.");
        }
    }
}

//  Loan Queue  (FIFO — first applied, first processed)
class LoanNode {
    long accNo;
    String loanType;
    double amount;
    int years;
    double total;
    String status;
    LoanNode next;

    LoanNode(long accNo, String loanType, double amount, int years, double total, String status) {
        this.accNo    = accNo;
        this.loanType = loanType;
        this.amount   = amount;
        this.years    = years;
        this.total    = total;
        this.status   = status;
        this.next     = null;
    }
}

class LoanQueue {
    LoanNode front = null;
    LoanNode rear  = null;

    void enqueue(long accNo, String loanType, double amount, int years, double total, String status) {
        LoanNode node = new LoanNode(accNo, loanType, amount, years, total, status);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    boolean isEmpty() {
        return front == null;
    }

    LoanNode peek() {
        return front;
    }

    LoanNode peekPending() {
        LoanNode cur = front;
        while (cur != null) {
            if (cur.status.equals("Pending")) return cur;
            cur = cur.next;
        }
        return null;
    }


    boolean updateStatus(long accNo, String newStatus) {
        LoanNode cur = front;
        while (cur != null) {
            if (cur.accNo == accNo) {
                if (cur.status.equals("Approved") || cur.status.equals("Rejected")) {
                    System.out.println("Loan already processed with status: " + cur.status);
                    return false;
                }
                cur.status = newStatus;
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    void checkStatus(long accNo) {
        LoanNode cur = front;
        boolean found = false;
        while (cur != null) {
            if (cur.accNo == accNo) {
                System.out.println("-------- Loan Details --------");
                System.out.println("Loan Type   : " + cur.loanType);
                System.out.println("Amount      : " + cur.amount);
                System.out.println("Years       : " + cur.years);
                System.out.println("Total Repay : " + cur.total);
                System.out.println("Status      : " + cur.status);
                System.out.println("------------------------------");
                found = true;
                break;
            }
            cur = cur.next;
        }
        if (!found) {
            System.out.println("No loan application found for this account.");
        }
    }

    void saveToFile() {
        try {
            FileWriter fw = new FileWriter("Loans.txt");
            LoanNode cur = front;
            while (cur != null) {
                fw.write(cur.accNo + "," + cur.loanType + "," + cur.amount
                        + "," + cur.years + "," + cur.total + "," + cur.status + "\n");
                cur = cur.next;
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving loans.");
        }
    }
}

public class accountDetails {
    Sll head = null, Cnode = null, NewNode = null, front = null, rear = null;
    Scanner sc = new Scanner(System.in);
    private static final String ADMIN_PASSWORD = "ABC@1189";

    public TransactionStack txnStack = new TransactionStack();
    public LoanQueue        loanQueue = new LoanQueue();

    void Details(long accountNumber, int branchCode, long phoneNumber,
                 String customerName, int PIN, String PAN,
                 String accountType, double balance) {
        NewNode = new Sll();
        NewNode.accountNumber = accountNumber;
        NewNode.branchCode    = branchCode;
        NewNode.customerName  = customerName;
        NewNode.phoneNumber   = phoneNumber;
        NewNode.PAN           = PAN;
        NewNode.PIN           = PIN;
        NewNode.IFSC          = "ABCN0011746";
        NewNode.accountType   = accountType;
        NewNode.balance       = balance;
        if (head == null) {
            head = NewNode;
            front = rear = head;
        } else {
            Cnode = head;
            while (Cnode.next != null) Cnode = Cnode.next;
            Cnode.next = NewNode;
            front = head;
            rear  = NewNode;
        }
    }

    void Deposit() {
        System.out.println("Enter your Account Number to Deposit");
        long acc = sc.nextLong();

        if (head == null) { System.out.println("No accounts exist"); return; }

        Cnode = head;
        boolean found = false;
        while (Cnode != null) {
            if (acc == Cnode.accountNumber) { found = true; break; }
            Cnode = Cnode.next;
        }

        if (!found) { System.out.println("Account does not exist. Please create one."); return; }

        System.out.println("Enter the amount to Deposit");
        long k = sc.nextLong();
        if (k <= 0) { System.out.println("Invalid amount."); return; }

        System.out.println("Enter 6 Digit PIN: ");
        int pin = sc.nextInt();
        sc.nextLine();

        if (pin == Cnode.PIN) {
            Cnode.balance += k;
            System.out.println("Balance Updated: " + Cnode.balance);
            txnStack.push(Cnode.accountNumber, "Deposit", k, Cnode.balance);
            txnStack.saveToFile();
            try { rewriteFile(); } catch (IOException e) { System.out.println("File update failed"); }
        } else {
            System.out.println("Invalid PIN Number.");
        }
    }

    void Withdraw() {
        System.out.println("Enter your Account Number to Withdraw");
        long acc = sc.nextLong();

        if (head == null) { System.out.println("No accounts exist"); return; }

        Cnode = head;
        boolean found = false;
        while (Cnode != null) {
            if (acc == Cnode.accountNumber) { found = true; break; }
            Cnode = Cnode.next;
        }

        if (!found) { System.out.println("Account does not exist. Please create one."); return; }

        System.out.println("Enter the amount to Withdraw");
        long k = sc.nextLong();
        if (k <= 0) { System.out.println("Invalid amount."); return; }

        System.out.println("Enter 6 Digit PIN: ");
        int pin = sc.nextInt();
        sc.nextLine();

        if (Cnode.balance >= k) {
            if (pin == Cnode.PIN) {
                Cnode.balance -= k;
                System.out.println("Balance Updated: " + Cnode.balance);
                txnStack.push(Cnode.accountNumber, "Withdraw", k, Cnode.balance);
                txnStack.saveToFile();
                try { rewriteFile(); } catch (IOException e) { System.out.println("File update failed"); }
            } else {
                System.out.println("Invalid PIN Number.");
            }
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    void Display() {
        System.out.println("Enter the Account Number to show Details: ");
        long acc = sc.nextLong();
        sc.nextLine();

        if (head == null) { System.out.println("No accounts exist"); return; }

        System.out.println("Enter the 6 Digit PIN: ");
        int pin = sc.nextInt();
        sc.nextLine();

        Cnode = head;
        boolean found = false;
        while (Cnode != null) {
            if (Cnode.accountNumber == acc) { found = true; break; }
            Cnode = Cnode.next;
        }

        if (found) {
            if (pin == Cnode.PIN) {
                System.out.println("Name          : " + Cnode.customerName);
                System.out.println("Phone Number  : " + Cnode.phoneNumber);
                System.out.println("Account Number: " + Cnode.accountNumber);
                System.out.println("Branch Code   : " + Cnode.branchCode);
                System.out.println("Account Type  : " + Cnode.accountType);
                System.out.println("IFSC Code     : " + Cnode.IFSC);
                System.out.println("Balance       : " + Cnode.balance);
            } else {
                System.out.println("Invalid PIN Number.");
            }
        } else {
            System.out.println("Account does not exist.");
        }
    }

    void loanRequest() {
        System.out.println("Enter Account Number:");
        long acc = sc.nextLong();
        sc.nextLine();

        System.out.println("Enter 6 Digit PIN: ");
        int pin = sc.nextInt();
        sc.nextLine();

        if (head == null) { System.out.println("Please create an account first."); return; }

        Cnode = head;
        boolean found = false;
        while (Cnode != null) {
            if (acc == Cnode.accountNumber) { found = true; break; }
            Cnode = Cnode.next;
        }

        if (!found) { System.out.println("Account does not exist."); return; }
        if (pin != Cnode.PIN) { System.out.println("Invalid PIN Number."); return; }

        System.out.println("Select Loan Type: Personal / Home / Vehicle / Education");
        String type = sc.nextLine();
        Cnode.loanType = type;

        System.out.println("Enter Loan Amount:");
        double amount = sc.nextDouble();
        sc.nextLine();
        Cnode.loanAmount = amount;

        System.out.println("Enter Years:");
        int years = sc.nextInt();
        sc.nextLine();
        Cnode.loanTime = years;

        double total = amount + (amount * 10 * years / 100);

        // Enqueue: goes to rear of FIFO queue
        loanQueue.enqueue(acc, type, amount, years, total, "Pending");
        loanQueue.saveToFile();
        System.out.println("Loan Request Submitted. Total Repayable (10% p.a.): " + total);
    }

    void loanProcess() {
        System.out.println("Enter Admin Password: ");
        String pass = sc.nextLine();
        if (!pass.equals(ADMIN_PASSWORD)) { System.out.println("Incorrect Password."); return; }

        if (loanQueue.isEmpty()) { System.out.println("No loan requests in queue."); return; }

        // Show the oldest PENDING loan so admin processes in arrival order
        LoanNode pending = loanQueue.peekPending();
        if (pending == null) {
            System.out.println("All loan requests have already been processed.");
            return;
        }

        System.out.println("-------- Oldest Pending Loan (Process This First) --------");
        System.out.println("Account No  : " + pending.accNo);
        System.out.println("Loan Type   : " + pending.loanType);
        System.out.println("Amount      : " + pending.amount);
        System.out.println("Years       : " + pending.years);
        System.out.println("Total Repay : " + pending.total);
        System.out.println("-----------------------------------------------------------");

        System.out.println("Enter Account Number to Approve / Reject:");
        long acc = sc.nextLong();
        sc.nextLine();

        Cnode = head;
        boolean found = false;
        while (Cnode != null) {
            if (acc == Cnode.accountNumber) { found = true; break; }
            Cnode = Cnode.next;
        }
        if (!found) { System.out.println("Account not found."); return; }

        System.out.println("1 Approve\n2 Reject");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid choice. Enter 1 to Approve or 2 to Reject.");
            return;
        }

        String status = (choice == 1) ? "Approved" : "Rejected";
        boolean updated = loanQueue.updateStatus(acc, status);
        if (updated) {
            loanQueue.saveToFile();
            System.out.println("Loan status updated to: " + status);
        } else {
            System.out.println("Loan request not found in queue.");
        }
    }

    void checkLoanStatus() {
        System.out.println("Enter Account Number:");
        long acc = sc.nextLong();
        sc.nextLine();
        loanQueue.checkStatus(acc);
    }

    void transactionHistory() {
        System.out.println("Enter Account Number:");
        long acc = sc.nextLong();
        sc.nextLine();

        if (head == null) { System.out.println("No Accounts Found."); return; }

        Cnode = head;
        boolean accountFound = false;
        while (Cnode != null) {
            if (acc == Cnode.accountNumber) { accountFound = true; break; }
            Cnode = Cnode.next;
        }

        if (!accountFound) { System.out.println("Account does not exist."); return; }

        txnStack.displayForAccount(acc);
    }

    void Reset_Pin() {
        System.out.println("Enter Your PAN Number to reset PIN.");
        String Pan = sc.nextLine();
        if (head == null) { System.out.println("No accounts exist."); return; }

        Cnode = head;
        boolean found = false;
        while (Cnode != null) {
            if (Pan.equals(Cnode.PAN)) { found = true; break; }
            Cnode = Cnode.next;
        }

        if (found) {
            System.out.println("Set New 6 Digit PIN for Account " + Cnode.accountNumber + ":");
            String userInput;
            while (true) {
                System.out.println("Please enter exactly 6 digits: ");
                userInput = sc.nextLine();
                if (userInput.length() == 6 && userInput.matches("\\d{6}")) break;
                else System.out.println("Invalid input. Please enter exactly 6 numeric digits.");
            }
            Cnode.PIN = Integer.parseInt(userInput);
            try { rewriteFile(); } catch (IOException e) { System.out.println("File update failed"); return; }
            System.out.println("PIN reset successfully.");
        } else {
            System.out.println("Account not found with the given PAN.");
        }
    }

    long getLastAccountNumber() {
        return (rear == null) ? 1234567890 : rear.accountNumber;
    }

    void updateDetails() {
        if (head == null) { System.out.println("No Accounts Found."); return; }
        Cnode = head;
        boolean found;

        System.out.println("1 Update Name\n2 Update Phone Number\n3 Update PAN");
        int Choice = sc.nextInt();
        sc.nextLine();

        switch (Choice) {
            case 1:
                found = false;
                System.out.println("Enter the Account Number: ");
                long acc = sc.nextLong();
                sc.nextLine();
                while (Cnode != null) {
                    if (Cnode.accountNumber == acc) { found = true; break; }
                    Cnode = Cnode.next;
                }
                if (found) {
                    System.out.println("Enter the New Name: ");
                    Cnode.customerName = sc.nextLine();
                    try { rewriteFile(); } catch (IOException e) { System.out.println("File update failed"); return; }
                    System.out.println("Name updated successfully.");
                } else {
                    System.out.println("No account found with number " + acc);
                }
                break;

            case 2:
                found = false;
                System.out.println("Enter the Previous Phone Number: ");
                long phn = sc.nextLong();
                sc.nextLine();
                while (Cnode != null) {
                    if (Cnode.phoneNumber == phn) { found = true; break; }
                    Cnode = Cnode.next;
                }
                if (found) {
                    System.out.println("Enter 6 Digit PIN to confirm: ");
                    int pinCheck2 = sc.nextInt();
                    sc.nextLine();
                    if (pinCheck2 != Cnode.PIN) { System.out.println("Invalid PIN. Update cancelled."); break; }
                    System.out.println("Enter the New Phone Number: ");
                    Cnode.phoneNumber = sc.nextLong();
                    sc.nextLine();
                    try { rewriteFile(); } catch (IOException e) { System.out.println("File update failed"); return; }
                    System.out.println("Phone Number updated successfully.");
                } else {
                    System.out.println("No account found with phone " + phn);
                }
                break;

            case 3:
                found = false;
                System.out.println("Enter the Previous PAN: ");
                String pan = sc.nextLine();
                while (Cnode != null) {
                    if (Cnode.PAN.equals(pan)) { found = true; break; }
                    Cnode = Cnode.next;
                }
                if (found) {
                    System.out.println("Enter 6 Digit PIN to confirm: ");
                    int pinCheck3 = sc.nextInt();
                    sc.nextLine();
                    if (pinCheck3 != Cnode.PIN) { System.out.println("Invalid PIN. Update cancelled."); break; }
                    System.out.println("Enter the New PAN: ");
                    Cnode.PAN = sc.nextLine();
                    try { rewriteFile(); } catch (IOException e) { System.out.println("File update failed"); return; }
                    System.out.println("PAN updated successfully.");
                } else {
                    System.out.println("No account found with PAN " + pan);
                }
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }


    void rewriteFile() throws IOException {
        if (head == null) { System.out.println("No accounts exist"); return; }
        FileWriter fw = new FileWriter("BankData.txt");
        fw.write("NAME,PHONE,ACCOUNTNUMBER,BRANCHCODE,ACCOUNTTYPE,PAN,PIN,BALANCE\n");
        Cnode = head;
        while (Cnode != null) {
            fw.write(Cnode.customerName + "," +
                    Cnode.phoneNumber + "," +
                    Cnode.accountNumber + "," +
                    Cnode.branchCode + "," +
                    Cnode.accountType + "," +
                    Cnode.PAN + "," +
                    Cnode.PIN + "," +
                    Cnode.balance + "\n");
            Cnode = Cnode.next;
        }
        fw.close();
    }

    void saveLoan(long accNo, String type, double amount, int years, double total, String status) {
        loanQueue.enqueue(accNo, type, amount, years, total, status);
        loanQueue.saveToFile();
    }
}