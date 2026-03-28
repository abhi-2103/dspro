package p1;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

class NoDataException extends Exception{
    NoDataException(String message)
    {
        super(message);
    }
}


class accountCreate{

    public String Name, accountType, IFSC = "ABCN0011746";
    private String PAN, userInput;
    public int branchCode;
    private int PIN;
    private long phoneNumber;
    public long accountNumber;
    public static int count = 1;
    protected long balance = 0;

    public void acceptDetails(Scanner sc, accountDetails obj) throws IOException, NoDataException {

        System.out.println("Enter The Required Details: ");

        System.out.println("Enter Your Full Name: ");
        this.Name = sc.nextLine();

        System.out.println("Enter Your Phone Number: ");
        this.phoneNumber = sc.nextLong();
        sc.nextLine();

        System.out.println("Enter your Branch Code(5 Digit Code): ");
        this.branchCode = sc.nextInt();
        sc.nextLine();

        System.out.println("Account Type: ");
        System.out.println("1. Savings Account\n2. Current Account\n3. Fixed Deposit Account\n4. Zero Account");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice)
        {
            case 1:
                this.accountType = "savings";
                break;
            case 2:
                this.accountType = "current";
                break;
            case 3:
                this.accountType = "fd";
                break;
            case 4:
                this.accountType = "zero";
                break;
            default:
                System.out.println("Account Type doesn't exist");
                return;
        }

        System.out.println("PAN Number (Enter in CAPITALS): ");
        this.PAN = sc.next();
        sc.nextLine();

        System.out.println("Your Pan has been Verified Successfully.");


        accountNumber = obj.getLastAccountNumber() + 1;
        System.out.println("Your Account Number is " + accountNumber);

        generatePIN(sc);

        System.out.println("Your Account has been Created Successfully.");
        obj.Details(accountNumber, branchCode, phoneNumber, Name, PIN, PAN, accountType, balance);
        writeToFile(accountNumber, branchCode, phoneNumber, Name, PIN, PAN, accountType, balance);
    }

    public void generatePIN(Scanner sc){
        int x = 0;
        System.out.println("Set The 6 Digit Pin for The Account " + accountNumber + ": ");
        while (true) {
            System.out.println("Please enter exactly 6 digits: ");
            userInput = sc.nextLine();
            if (userInput.length() == 6 && userInput.matches("\\d{6}")) {
                break;
            } else {
                System.out.println("Invalid input. Please enter exactly 6 numeric digits.");
            }
        }
        this.PIN = Integer.parseInt(userInput);
    }


    public void writeToFile(long accountNumber, int branchCode, long phoneNumber, String customerName, int PIN, String PAN, String accountType, double balance) throws IOException {
        File file = new File("BankData.txt");
        FileWriter fa = new FileWriter(file, true);
        fa.write(customerName + "," + phoneNumber + "," + accountNumber + "," + branchCode + "," + accountType + "," + PAN + "," + PIN + "," + balance + "\n");
        fa.close();
    }
}