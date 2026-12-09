import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double bankAccount = 0.0;
        boolean occuring = true;

        // Crie o Scanner apenas UMA vez, fora do while
        Scanner sc = new Scanner(System.in);

        System.out.println("Your bank account has " + bankAccount + " Dollars.");
        System.out.println("What do you want to do?");
        System.out.println("(Extract + number)");
        System.out.println("(Add + number)");
        System.out.println("End - Finish");

        while (occuring) {
            if (sc.hasNext()) {
                // Guarda a palavra digitada para testar nos ifs sem pular entradas
                String comando = sc.next();

                if (comando.equalsIgnoreCase("Extract")) {
                    if (sc.hasNextDouble()) {
                        double valor = sc.nextDouble();

                        if (valor <= 0) {
                            System.out.println("Invalid amount.");
                        } else if (valor > bankAccount) {
                            System.out.println("Can't extract. Account balance is " + bankAccount);
                        } else {
                            System.out.println("Extracting " + valor);
                            bankAccount -= valor;
                            System.out.println("Your account now has " + bankAccount);
                        }
                    } else {
                        System.out.println("Please enter a valid number after Extract.");
                        sc.next(); // Limpa a entrada inválida
                    }

                } else if (comando.equalsIgnoreCase("Add")) {
                    if (sc.hasNextDouble()) {
                        double valor = sc.nextDouble();

                        if (valor <= 0) {
                            System.out.println("Invalid amount.");
                        } else {
                            System.out.println("Adding " + valor);
                            bankAccount += valor;
                            System.out.println("Your account now has " + bankAccount);
                        }
                    } else {
                        System.out.println("Please enter a valid number after Add.");
                        sc.next(); // Limpa a entrada inválida
                    }

                } else if (comando.equalsIgnoreCase("End")) {
                    System.out.println("Ending...");
                    occuring = false;

                } else {
                    System.out.println("Error, try again.");
                }
            }
        }

        // Feche o Scanner apenas quando o programa terminar
        sc.close();
    }
}
