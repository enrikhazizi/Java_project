import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final Marketplace marketplace = new Marketplace();
    private final Scanner in = new Scanner(System.in);
    private User current;

    public static void main(String[] args) {
        new Menu().run();
    }

    public void run() {
        System.out.println("=== Student Marketplace ===");
        login();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = ask("Choose: ");
            try {
                switch (choice) {
                    case "1":
                        postListing();
                        break;
                    case "2":
                        browse();
                        break;
                    case "3":
                        makeOffer();
                        break;
                    case "4":
                        acceptOffer();
                        break;
                    case "5":
                        myStuff();
                        break;
                    case "6":
                        login();
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose a number from the menu.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println("\nLogged in as: " + current);
        System.out.println("1. Post a listing");
        System.out.println("2. Browse by type");
        System.out.println("3. Make an offer");
        System.out.println("4. Accept an offer");
        System.out.println("5. My listings and offers");
        System.out.println("6. Switch user");
        System.out.println("0. Exit");
    }

    private void login() {
        while (true) {
            try {
                current = marketplace.loginOrRegister(ask("Your name: "));
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void postListing() {
        String type = askType();
        String title = ask("Title: ");
        double price = askDouble("Price: ");
        Condition condition = askCondition();

        switch (type) {
            case "book":
                marketplace.postBook(current, title, price, condition, ask("Author: "));
                break;
            case "electronics":
                marketplace.postElectronics(current, title, price, condition, askDate("Warranty date (yyyy-mm-dd): "));
                break;
            default:
                marketplace.postFurniture(current, title, price, condition, ask("Material: "));
        }
        System.out.println("Listing posted.");
    }

    private void browse() {
        List<Listing> found = marketplace.browseByType(askType());
        if (found.isEmpty()) {
            System.out.println("No open listings of that type.");
            return;
        }
        for (Listing l : found) {
            System.out.println("#" + marketplace.numberOf(l) + "  " + l.describe());
        }
    }

    private void makeOffer() {
        int number = askInt("Listing number: ");
        double amount = askDouble("Your offer: ");
        marketplace.makeOffer(current, number, amount);
        System.out.println("Offer sent.");
    }

    private void acceptOffer() {
        boolean any = false;
        for (Listing l : marketplace.listingsOf(current)) {
            if (l.isOpen() && !l.getOffers().isEmpty()) {
                any = true;
                printListingWithOffers(l);
            }
        }
        if (!any) {
            System.out.println("You have no open listings with offers.");
            return;
        }
        int listingNumber = askInt("Listing number: ");
        int offerNumber = askInt("Offer number to accept: ");
        marketplace.acceptOffer(current, listingNumber, offerNumber);
        System.out.println("Offer accepted. The listing is closed and the other offers were turned down.");
    }

    private void myStuff() {
        System.out.println("--- My listings ---");
        List<Listing> mine = marketplace.listingsOf(current);
        if (mine.isEmpty()) {
            System.out.println("(none)");
        }
        for (Listing l : mine) {
            printListingWithOffers(l);
        }
        System.out.println("--- Offers I made ---");
        List<Listing> offered = marketplace.listingsWithOffersFrom(current);
        if (offered.isEmpty()) {
            System.out.println("(none)");
        }
        for (Listing l : offered) {
            System.out.println("#" + marketplace.numberOf(l) + "  " + l.describe());
            for (Offer o : l.getOffers()) {
                if (o.getBuyer() == current) {
                    System.out.println("      " + o);
                }
            }
        }
    }

    private void printListingWithOffers(Listing l) {
        System.out.println("#" + marketplace.numberOf(l) + "  " + l.describe()
                + (l.isOpen() ? "" : "  [CLOSED]"));
        List<Offer> offers = l.getOffers();
        for (int i = 0; i < offers.size(); i++) {
            System.out.println("      " + (i + 1) + ") " + offers.get(i));
        }
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private int askInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(ask(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double askDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(ask(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    private LocalDate askDate(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(ask(prompt));
            } catch (DateTimeParseException e) {
                System.out.println("Use the format yyyy-mm-dd.");
            }
        }
    }

    private String askType() {
        while (true) {
            String t = ask("Type (book / electronics / furniture): ").toLowerCase();
            if (t.equals("book") || t.equals("electronics") || t.equals("furniture")) {
                return t;
            }
            System.out.println("Unknown type.");
        }
    }

    private Condition askCondition() {
        while (true) {
            try {
                return Condition.valueOf(ask("Condition (NEW / GOOD / WORN): ").toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Unknown condition.");
            }
        }
    }
}
