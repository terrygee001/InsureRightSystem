import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main class for InsureRight system.
 * Handles menu, user input and exception handling.
 */
public class InsureRight {

    static Scanner scanner = new Scanner(System.in);

    // max 10 clients (simple storage)
    static Client[] clients = new Client[10];
    static int clientCount = 0;

    public static void main(String[] args) {

        int choice = 0;
        int processedOperations = 0;

        do {
            try {
                displayMenu();
                choice = getIntegerInput("Enter your choice: ");

                switch (choice) {
                    case 1:
                        registerClient();
                        break;
                    case 2:
                        addPolicyToClient();
                        break;
                    case 3:
                        removePolicyFromClient();
                        break;
                    case 4:
                        printSingleClient();
                        break;
                    case 5:
                        printAllClients();
                        break;
                    case 6:
                        System.out.println("Exiting system...");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }

                processedOperations++;

            } catch (InputMismatchException e) {
                System.out.println("Exception: java.util.InputMismatchException");
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format.");
            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage());
            } finally {
                // always runs 
                System.out.println("System ready for next operation...\n");
            }

        } while (choice != 6);

        // final summary
        System.out.println("Total operations processed: " + processedOperations);
    }

    // ================= MENU =================
    public static void displayMenu() {
        System.out.println("===== INSURERIGHT MENU =====");
        System.out.println("1. Register Client");
        System.out.println("2. Add Policy to Client");
        System.out.println("3. Remove Policy from Client");
        System.out.println("4. Print Client Details");
        System.out.println("5. Print All Clients");
        System.out.println("6. Exit");
    }

    // ================= REGISTER =================
    public static void registerClient() {
        try {
            if (clientCount >= clients.length) {
                throw new Exception("Client storage full");
            }

            System.out.print("Enter Client ID (CL-XXXX): ");
            String id = scanner.next();

            // check duplicate client ID
            for (int i = 0; i < clientCount; i++) {
                if (clients[i].getClientId().equals(id)) {
                    throw new Exception("Client ID already registered");
                }
            }

            System.out.print("Enter Client Name: ");
            scanner.nextLine(); // clear buffer
            String name = scanner.nextLine();

            double income;
            while (true) {
                income = getDoubleInput("Enter Monthly Income: ");
                if (income <= 0) {
                    System.out.println("Exception: Income must be positive. Try again.");
                } else {
                    break;
                }
            }

            Client client = new Client(id, name, income);
            clients[clientCount++] = client;

            System.out.println("Client registered successfully!");

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }

    // ================= SELECT CLIENT =================
    public static Client selectClient() {

        if (clientCount == 0) {
            System.out.println("No clients registered yet.");
            return null;
        }

        System.out.println("Registered Clients:");

        for (int i = 0; i < clientCount; i++) {
            System.out.println((i + 1) + ". " +
                    clients[i].getClientId() + " - " +
                    clients[i].getClientName());

            if (clients[i].getPoliciesCount() > 0) {
                System.out.println("   Policies:");
                clients[i].printPolicies();
            }
        }

        while (true) {
            int choice = getIntegerInput("Select client (1-" + clientCount + "): ");

            if (choice >= 1 && choice <= clientCount) {
                return clients[choice - 1];
            }

            System.out.println("Invalid choice. Try again.");
        }
    }

    // ================= ADD POLICY =================
    public static void addPolicyToClient() {
        try {
            Client client = selectClient();
            if (client == null) return;

            System.out.println("Select Policy Type:");
            System.out.println("1. Health");
            System.out.println("2. Motor");
            System.out.println("3. Home");

            int type = getIntegerInput("Choice: ");

            System.out.print("Enter Policy ID (PL-XXXX): ");
            String policyId = scanner.next();

            System.out.print("Enter Provider Name: ");
            scanner.nextLine();
            String provider = scanner.nextLine();

            double coverage = getDoubleInput("Enter Coverage Amount: ");

            Policy policy = null;

            switch (type) {
                case 1:
                    int age = getIntegerInput("Enter Age: ");
                    System.out.print("Pre-existing condition (true/false): ");
                    boolean pre = scanner.nextBoolean();
                    policy = new HealthPolicy(policyId, provider, coverage, age, pre);
                    break;

                case 2:
                    double vehicleValue = getDoubleInput("Enter Vehicle Value: ");
                    int years = getIntegerInput("Years No Claims: ");
                    policy = new MotorPolicy(policyId, provider, coverage, vehicleValue, years);
                    break;

                case 3:
                    double sqm = getDoubleInput("Property Size (sqm): ");
                    System.out.print("Flood Risk (true/false): ");
                    boolean flood = scanner.nextBoolean();
                    policy = new HomePolicy(policyId, provider, coverage, sqm, flood);
                    break;

                default:
                    System.out.println("Invalid policy type");
                    return;
            }

            client.addPolicy(policy);

            System.out.println("Policy added successfully to client " + client.getClientId());

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Returning to menu.");
        }
    }

    // ================= REMOVE POLICY =================
    public static void removePolicyFromClient() {
        try {
            Client client = selectClient();
            if (client == null) return;

            if (client.getPoliciesCount() == 0) {
                System.out.println("Client has no policies.");
                return;
            }

            System.out.println("Client Policies:");

            for (int i = 0; i < client.getPoliciesCount(); i++) {
                Policy p = client.getPolicy(i);

                if (p != null) {
                    String type = p.getClass().getSimpleName().replace("Policy", "");

                    System.out.printf("%d: %s (%s) Provider: %s Coverage: £%.2f Premium: £%.2f\n",
                            i + 1,
                            p.getPolicyId(),
                            type,
                            p.getProviderName(),
                            p.getCoverageAmount(),
                            p.monthlyPremium());
                }
            }

            while (true) {
                int choice = getIntegerInput("Enter policy number to remove: ");

                if (choice >= 1 && choice <= client.getPoliciesCount()) {
                    client.removePolicy(choice - 1);
                    System.out.println("Policy removed successfully!");
                    break;
                }

                System.out.println("Invalid choice. Try again.");
            }

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Returning to menu.");
        }
    }

    // ================= PRINT =================
    public static void printSingleClient() {
        try {
            Client client = selectClient();
            if (client != null) {
                client.printSummary();
            }
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }

    public static void printAllClients() {

        int processed = 0;

        try {
            if (clientCount == 0) {
                throw new Exception("No clients available");
            }

            System.out.println("=== ALL REGISTERED CLIENTS ===");

            for (int i = 0; i < clientCount; i++) {
                clients[i].printSummary();
                System.out.println("----------------------------------------");
                processed++;
            }

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());

        } finally {
            
            System.out.println("Clients processed: " + processed);
        }
    }

    // ================= SAFE INPUT =================
    public static int getIntegerInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Exception: java.util.InputMismatchException");
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    public static double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Exception: java.util.InputMismatchException");
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }
}