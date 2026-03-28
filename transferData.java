package p1;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class transferData {

    public void DataTransfer(accountDetails obj) {
        loadAccounts(obj);
        loadTransactions(obj);
        loadLoans(obj);
    }

    private String readFile(String filename) throws IOException {
        FileReader fr = new FileReader(filename);
        String data = "";
        int ch;
        while ((ch = fr.read()) != -1) {
            data += (char) ch;
        }
        fr.close();
        return data;
    }

    private void loadAccounts(accountDetails obj) {
        try {
            String data = readFile("BankData.txt");
            String[] lines = data.split("\n");

            // i = 1 to skip the header row
            for (int i = 1; i < lines.length; i++) {
                if (lines[i].trim().isEmpty()) continue;

                String[] details = lines[i].split(",");
                if (details.length < 8) continue;

                String customerName = details[0];
                long   phoneNumber  = Long.parseLong(details[1]);
                long   acc          = Long.parseLong(details[2]);
                int    bcode        = Integer.parseInt(details[3]);
                String accountType  = details[4];
                String PAN          = details[5];
                int    pin          = Integer.parseInt(details[6]);
                double balance      = Double.parseDouble(details[7]);

                obj.Details(acc, bcode, phoneNumber, customerName, pin, PAN, accountType, balance);
            }
        } catch (FileNotFoundException e) {
            System.out.println("BankData.txt not found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error reading BankData.txt");
        }
    }

    private void loadTransactions(accountDetails obj) {
        try {
            String data = readFile("Transactions.txt");
            String[] lines = data.split("\n");

            for (int i = 0; i < lines.length; i++) {
                if (lines[i].trim().isEmpty()) continue;

                String[] parts = lines[i].split(",");
                if (parts.length < 4) continue;

                long   accNo   = Long.parseLong(parts[0]);
                String type    = parts[1];
                double amount  = Double.parseDouble(parts[2]);
                double balance = Double.parseDouble(parts[3]);

                obj.txnStack.push(accNo, type, amount, balance);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Transactions.txt not found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error reading Transactions.txt");
        }
    }

    private void loadLoans(accountDetails obj) {
        try {
            String data = readFile("Loans.txt");
            String[] lines = data.split("\n");

            for (int i = 0; i < lines.length; i++) {
                if (lines[i].trim().isEmpty()) continue;

                String[] parts = lines[i].split(",");
                if (parts.length < 6) continue;

                long   accNo    = Long.parseLong(parts[0]);
                String loanType = parts[1];
                double amount   = Double.parseDouble(parts[2]);
                int    years    = Integer.parseInt(parts[3]);
                double total    = Double.parseDouble(parts[4]);
                String status   = parts[5];

                obj.loanQueue.enqueue(accNo, loanType, amount, years, total, status);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Loans.txt not found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error reading Loans.txt");
        }
    }
}