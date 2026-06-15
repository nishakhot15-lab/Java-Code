package Exception;
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
class InvalidPinException extends Exception {
    public InvalidPinException(String message) {
        super(message);
    }
}
class NetworkFailureException extends Exception {
    public NetworkFailureException(String message) {
        super(message);
    }
}
class ATM {
    private final int correctPin = 1234;
    private final double accountBalance = 2000.0;
    private final boolean isNetworkConnected = true;

    public void withdrawMoney(int enteredPin, double requestedAmount)
            throws InvalidPinException, NetworkFailureException, InsufficientFundsException {

        if (enteredPin != correctPin) {
            throw new InvalidPinException("Invalid PIN");
        }


        if (!isNetworkConnected) {
            throw new NetworkFailureException("Network Connection Failed");
        }

        if (requestedAmount > accountBalance) {
            throw new InsufficientFundsException("Insufficient Balance");
        }

        System.out.println("Success: ₹" + requestedAmount + " dispensed successfully!");
    }
}

public class Task
{

    public static void main(String[] args) {
        ATM atmMachine = new ATM();


        int userPin = 1234;
        double amountToWithdraw = 5000.0;

        System.out.println("ATM Transaction Started");
        System.out.println("Requested Amount: ₹" + amountToWithdraw);

        try {
            atmMachine.withdrawMoney(userPin, amountToWithdraw);
        }
        catch (InvalidPinException e) {
            System.out.println("Exception Triggered: \"" + e.getMessage() + "\"");
        }
        catch (NetworkFailureException e) {
            System.out.println("Exception Triggered: \"" + e.getMessage() + "\"");
        }
        catch (InsufficientFundsException e) {
            System.out.println("Exception Triggered: \"" + e.getMessage() + "\"");
        }
        finally {
            System.out.println("Action: Please collect your ATM card.");
            System.out.println("Transaction Ended");
        }
    }
}

