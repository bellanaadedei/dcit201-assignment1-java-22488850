// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 1 - Encapsulation (WalletTest)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet fred = new MoMoWallet("Fred Safo", "0241234567", "1234");
        MoMoWallet bella = new MoMoWallet("Bella Naa", "0559876543", "4321");

        System.out.println("Deposits");
        System.out.println("Deposit 1500 to Fred: " + fred.deposit(1500));
        System.out.println("Deposit -50 to Fred : " + fred.deposit(-50));
        System.out.println("Deposit 0 to Fred : " + fred.deposit(0));
        System.out.println("Deposit 10000 to Bella: " + bella.deposit(10000));

        System.out.println("\nWithdrawals");
        System.out.println("Withdraw 100 with wrong PIN : " + fred.withdraw(100, "0000"));
        System.out.println("Withdraw 300 with correct PIN: " + fred.withdraw(300, "1234"));
        System.out.println("Fred's balance: " + fred.getBalance());
        System.out.println("Withdraw 2000 (more than balance): " + fred.withdraw(2000, "1234"));
        System.out.println("Withdraw -10 : " + fred.withdraw(-10, "1234"));

        System.out.println("\nTransfers");
        System.out.println("Fred sends 200 to bella: " + fred.transfer(bella, 200, "1234"));
        System.out.println("Fred sends 50 to null : " + fred.transfer(null, 50, "1234"));
        System.out.println("Fred sends 50 to herself : " + fred.transfer(fred, 50, "1234"));
        System.out.println("Fred sends 50 with wrong PIN : " + fred.transfer(bella, 50, "9999"));

        System.out.println("\nDaily limit (GHS " + MoMoWallet.DAILY_LIMIT + ")");
        System.out.println("Withdraw 4000 from Bella: " + bella.withdraw(4000, "4321"));
        System.out.println("Withdraw 1500 from Bella : " + bella.withdraw(1500, "4321"));
        System.out.println("Bella still has enough money: balance = " + bella.getBalance());
        System.out.println("Withdraw 1000 from bella : " + bella.withdraw(1000, "4321"));
        System.out.println("Withdraw 1 more from bella : " + bella.withdraw(1, "4321"));

        System.out.println("\nPIN change");
        System.out.println("Change PIN with wrong old PIN : " + fred.changePin("0000", "5555"));
        System.out.println("Change PIN to 'abc' : " + fred.changePin("1234", "abc"));
        System.out.println("Change PIN 1234 -> 5555: " + fred.changePin("1234", "5555"));
        System.out.println("Withdraw 10 with old PIN : " + fred.withdraw(10, "1234"));
        System.out.println("Withdraw 10 with new PIN: " + fred.withdraw(10, "5555"));

        System.out.println("\nInvalid wallets");
        tryCreate("Yaw", "12345", "1234");          // too short
        tryCreate("Yaw", "1241234567", "1234");     // does not start with 0
        tryCreate("Yaw", "02412345ab", "1234");     // letters
        tryCreate("Yaw", "0241234567", "12");       // bad PIN
        tryCreate("Yaw", "0241234567", "12ab");     // bad PIN

        System.out.println("\nFinal state");
        System.out.println(fred + "  | transactions: " + fred.getTransactionCount());
        System.out.println(bella + "  | transactions: " + bella.getTransactionCount());
    }

    private static void tryCreate(String name, String phone, String pin) {
        try {
            new MoMoWallet(name, phone, pin);
            System.out.println("Created wallet for phone=" + phone + ", pin=" + pin);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage() + "  [phone=" + phone + ", pin=" + pin + "]");
        }
    }
}
