public class Main {

    public static void main(String[] args) {

        // Instance du Compte courant
        CheckingAccount checkingAccount = new CheckingAccount();
        checkingAccount.account = "CC-001";
        checkingAccount.balance = 150000.00;
        checkingAccount.limit   = 2000000.00;

        // on lit et affiche les attributs
        System.out.println("=== Compte Courant ===");
        System.out.println("Numéro  : " + checkingAccount.account);
        System.out.println("Solde   : " + checkingAccount.balance + " FCFA");
        System.out.println("Limite  : " + checkingAccount.limit   + " FCFA");

        // Instance du Compte épargne
        SavingsAccount savingsAccount = new SavingsAccount();
        savingsAccount.account      = "CE-002";
        savingsAccount.balance      = 850000.00;
        savingsAccount.interestRate = 3.5;

        System.out.println("\n=== Compte Épargne ===");
        System.out.println("Numéro        : " + savingsAccount.account);
        System.out.println("Solde         : " + savingsAccount.balance + " FCFA");
        System.out.println("Taux d'intérêt: " + savingsAccount.interestRate + " %");

        // Instance du  Certificat de dépôt
        COD cod = new COD();
        cod.account        = "CD-003";
        cod.balance        = 2000000.00;
        cod.maturityMonths = 24;

        System.out.println("\n=== Certificat de Dépôt ===");
        System.out.println("Numéro   : " + cod.account);
        System.out.println("Solde    : " + cod.balance + " FCFA");
        System.out.println("Maturité : " + cod.maturityMonths + " mois");
    }
}