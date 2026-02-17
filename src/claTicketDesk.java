import java.util.Scanner;

public class claTicketDesk {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] tickets = new String[5]; // stores 5 tickets
        int count = 0; boolean running = true;

        while (running) {

            System.out.println("\n Please select an option");
            System.out.println("1. Create Ticket");
            System.out.println("2. Update Ticket");
            System.out.println("3. Delete Ticket");
            System.out.println("4. Exit");

            String choice = input.nextLine();

            // 1st option create
            if (choice.equals("1")) {

                if (count >= tickets.length) {
                    System.out.println("Ticket storage full.");
                } else {System.out.print("Enter ticket description: ");
                    tickets[count] = input.nextLine(); count++;
                    System.out.println("Ticket created.");
                }
            }

            // 2nd option update
            else if (choice.equals("2")) {

                System.out.print("Enter ticket number (0 to " + (count - 1) + "): ");
                int index = Integer.parseInt(input.nextLine());

                if (index >= 0 && index < count) {
                    System.out.print("Enter new description: ");
                    tickets[index] = input.nextLine();
                    System.out.println("Ticket updated.");
                } else {System.out.println("Invalid ticket number.");
                }
            }

            // 3rd option delete
            else if (choice.equals("3")) {

                System.out.print("Enter ticket number (0 to " + (count - 1) + "): ");
                int index = Integer.parseInt(input.nextLine());

                if (index >= 0 && index < count) {

                    for (int i = index; i < count - 1; i++) {
                        tickets[i] = tickets[i + 1];
                    }

                    tickets[count - 1] = null;
                    count--;

                    System.out.println("Ticket deleted.");
                } else {System.out.println("Invalid ticket number.");
                }
            }
            // 4th option exit
            else if (choice.equals("4")) {
                running = false;
            }
            else {System.out.println("Invalid choice.");
            }
        }

        input.close();
        System.out.println("Thank you");
    }
}