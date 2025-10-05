import java.util.Scanner;

abstract class Account {
    protected double interestRate;
    protected double amount;

    public abstract double calculateInterest() throws InvalidValueException;
}

class FDAccount extends Account {
    private int noOfDays;
    private int ageOfACHolder;

    public FDAccount(double amount, int noOfDays, int ageOfACHolder) {
        this.amount = amount;
        this.noOfDays = noOfDays;
        this.ageOfACHolder = ageOfACHolder;
    }

    @Override
    public double calculateInterest() throws InvalidValueException {
        if (amount < 0 || noOfDays < 0 || ageOfACHolder < 0) {
            throw new InvalidValueException("Invalid input. Please enter non-negative values.");
        }

        double rate = 0;
        boolean isSeniorCitizen = ageOfACHolder >= 60;

        if (amount < 10000000) {
            if (noOfDays >= 7 && noOfDays <= 14) {
                rate = isSeniorCitizen ? 5.00 : 4.50;
            } else if (noOfDays >= 15 && noOfDays <= 29) {
                rate = isSeniorCitizen ? 5.25 : 4.75;
            } else if (noOfDays >= 30 && noOfDays <= 45) {
                rate = isSeniorCitizen ? 6.00 : 5.50;
            } else if (noOfDays >= 46 && noOfDays <= 60) {
                rate = isSeniorCitizen ? 7.50 : 7.00;
            } else if (noOfDays >= 61 && noOfDays <= 184) {
                rate = isSeniorCitizen ? 8.00 : 7.50;
            } else if (noOfDays >= 185 && noOfDays <= 365) {
                rate = isSeniorCitizen ? 8.50 : 8.00;
            }
        } else {
            if (noOfDays >= 7 && noOfDays <= 14) {
                rate = 6.50;
            } else if (noOfDays >= 15 && noOfDays <= 29) {
                rate = 6.75;
            } else if (noOfDays >= 30 && noOfDays <= 45) {
                rate = 6.75;
            } else if (noOfDays >= 46 && noOfDays <= 60) {
                rate = 8.00;
            } else if (noOfDays >= 61 && noOfDays <= 184) {
                rate = 8.50;
            } else if (noOfDays >= 185 && noOfDays <= 365) {
                rate = 10.00;
            }
        }

        return amount * rate / 100;
    }
}

class SBAccount extends Account {
    private String accountType;

    public SBAccount(double amount, String accountType) {
        this.amount = amount;
        this.accountType = accountType;
    }

    @Override
    public double calculateInterest() throws InvalidValueException {
        if (amount < 0) {
            throw new InvalidValueException("Invalid amount. Please enter non-negative values.");
        }

        if (accountType.equalsIgnoreCase("Normal")) {
            interestRate = 4.0;
        } else if (accountType.equalsIgnoreCase("NRI")) {
            interestRate = 6.0;
        }

        return amount * interestRate / 100;
    }
}

class RDAccount extends Account {
    private int noOfMonths;
    private double monthlyAmount;
    private int ageOfACHolder;

    public RDAccount(double monthlyAmount, int noOfMonths, int ageOfACHolder) {
        this.monthlyAmount = monthlyAmount;
        this.noOfMonths = noOfMonths;
        this.ageOfACHolder = ageOfACHolder;
    }

    @Override
    public double calculateInterest() throws InvalidValueException {
        if (monthlyAmount < 0 || noOfMonths < 0 || ageOfACHolder < 0) {
            throw new InvalidValueException("Invalid input. Please enter non-negative values.");
        }

        double rate = 0;
        boolean isSeniorCitizen = ageOfACHolder >= 60;

        switch (noOfMonths) {
            case 6:
                rate = isSeniorCitizen ? 8.00 : 7.50;
                break;
            case 9:
                rate = isSeniorCitizen ? 8.25 : 7.75;
                break;
            case 12:
                rate = isSeniorCitizen ? 8.50 : 8.00;
                break;
            case 15:
                rate = isSeniorCitizen ? 8.75 : 8.25;
                break;
            case 18:
                rate = isSeniorCitizen ? 9.00 : 8.50;
                break;
            case 21:
                rate = isSeniorCitizen ? 9.25 : 8.75;
                break;
        }

        return monthlyAmount * noOfMonths * rate / 100;
    }
}

class InvalidValueException extends Exception {
    public InvalidValueException(String message) {
        super(message);
    }
}

public class InterestCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("MAIN_MENU");
            System.out.println("---");
            System.out.println("1. Interest Calculator - SB");
            System.out.println("2. Interest Calculator - FD");
            System.out.println("3. Interest Calculator - RD");
            System.out.println("4. Exit");
            System.out.print("Enter your option (1..4): ");
            option = scanner.nextInt();

            try {
                switch (option) {
                    case 1:
                        System.out.print("Enter the Average amount in your account: ");
                        double sbAmount = scanner.nextDouble();
                        System.out.print("Enter account type (Normal/NRI): ");
                        String accountType = scanner.next();
                        SBAccount sbAccount = new SBAccount(sbAmount, accountType);
                        System.out.println("Interest gained: Rs. " + sbAccount.calculateInterest());
                        break;

                    case 2:
                        System.out.print("Enter the FD amount: ");
                        double fdAmount = scanner.nextDouble();
                        System.out.print("Enter the number of days: ");
                        int days = scanner.nextInt();
                        System.out.print("Enter your age: ");
                        int fdAge = scanner.nextInt();
                        FDAccount fdAccount = new FDAccount(fdAmount, days, fdAge);
                        System.out.println("Interest gained is: Rs. " + fdAccount.calculateInterest());
                        break;

                    case 3:
                        System.out.print("Enter the monthly amount: ");
                        double rdMonthlyAmount = scanner.nextDouble();
                        System.out.print("Enter the number of months: ");
                        int months = scanner.nextInt();
                        System.out.print("Enter your age: ");
                        int rdAge = scanner.nextInt();
                        RDAccount rdAccount = new RDAccount(rdMonthlyAmount, months, rdAge);
                        System.out.println("Interest gained is: Rs. " + rdAccount.calculateInterest());
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InvalidValueException e) {
                System.out.println(e.getMessage());
            }
            System.out.println();
        } while (option != 4);

        scanner.close();
    }
}