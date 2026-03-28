package p1;

import java.io.IOException;
import java.util.Scanner;

public class BMS {
    public static void main(String[] args) throws IOException, NoDataException {
        accountCreate obj1 = new accountCreate();
        accountDetails obj2 = new accountDetails();
        transferData k = new transferData();
        k.DataTransfer(obj2);
        Scanner sc = new Scanner(System.in);
        String Choice;
        System.out.println();
        System.out.println();
        do {
            System.out.println("=============== WELCOME TO ABC BANK ===============");
            System.out.println("================ Choose a Service =================");
            System.out.println("‖ ----------------------------------------------- ‖");
            System.out.println("‖ |   Option  |                 Service         | ‖");
            System.out.println("‖ |-----------|---------------------------------| ‖");
            System.out.println("‖ |     1     |              Create Account     | ‖");
            System.out.println("‖ |     2     |                 Deposit         | ‖");
            System.out.println("‖ |     3     |                 Withdraw        | ‖");
            System.out.println("‖ |     4     |     E-PassBook(Display Details) | ‖");
            System.out.println("‖ |     5     |            Loan Application     | ‖");
            System.out.println("‖ |     6     |        Loan Application Status  | ‖");
            System.out.println("‖ |     7     |              Loan Approval      | ‖");
            System.out.println("‖ |     8     |              Update Details     | ‖");
            System.out.println("‖ |     9     |           Transaction History   | ‖");
            System.out.println("‖ |     10    |                Reset PIN        | ‖");
            System.out.println("‖ ----------------------------------------------- ‖");
            System.out.println("===================================================");
            System.out.println("Enter Your Service");
            int option = sc.nextInt();
            sc.nextLine();
            switch(option)
            {
                case 1:
                    obj1.acceptDetails(sc, obj2);
                    break;
                case 2:
                    obj2.Deposit();
                    break;
                case 3:
                    obj2.Withdraw();
                    break;
                case 4:
                    obj2.Display();
                    break;
                case 5:
                    obj2.loanRequest();
                    break;
                case 6:
                    obj2.checkLoanStatus();
                    break;
                case 8:
                    obj2.updateDetails();
                    break;
                case 9:
                    obj2.transactionHistory();
                    break;
                case 10:
                    obj2.Reset_Pin();
                    break;
                case 7:
                    obj2.loanProcess();
                    break;
                default:
                    System.out.println("Invalid Choice.");
                    break;
            }
            System.out.println("Enter -- Y to Continue | N to Exit");
            Choice = sc.nextLine();
        }while(Choice.equals("y") || Choice.equals("Y"));
        System.out.println();
        System.out.println("Thank You For Choosing ABC Bank.");
    }
}