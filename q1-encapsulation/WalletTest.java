// Name: Zelda Dzifa Sefordzi
// Student ID: 22485015
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet Jane = new MoMoWallet("Jane Smith", "0242244567", "2244");
        MoMoWallet Anne = new MoMoWallet("Anne Walker", "0209876543", "1133");

        System.out.println("Valid deposit: " + Jane.deposit(8000));
        System.out.println("Invalid deposit: " + Jane.deposit(-50));
        System.out.println("Wrong PIN: " + Jane.withdraw(100, "0000"));
        System.out.println("Good withdrawal: " + Jane.withdraw(500, "2244"));
        System.out.println("Transfer: " + Jane.transfer(Anne, 300, "2244"));
        System.out.println("More than balance: " + Anne.withdraw(1000, "1133"));
        System.out.println("Over daily limit: " + Jane.withdraw(4500, "2244"));
        System.out.println("PIN change: " + Jane.changePin("2244", "4422"));

        try {
            new MoMoWallet("Bad Number", "22445", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(Jane);
        System.out.println(Anne);
    }
}