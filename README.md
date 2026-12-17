*This project was made by Enrik Hazizi, Martin Shytllari, and Rubin Vrapi.*

# Student Marketplace

## Description

Student Marketplace is a console-based Java application designed for students to buy and sell used books, electronics, and furniture. The primary goal of this project is to apply Object-Oriented Programming (OOP) principles—such as inheritance, abstraction, encapsulation, and enums—to build a structured domain model for managing listings, users, and buyer offers.

In addition to posting and browsing items by category, the program handles a complete offer lifecycle where buyers can submit offers and sellers can accept one, automatically closing the listing and rejecting competing offers.

## Instructions

### Prerequisites

* Java Development Kit (JDK) installed on your system.

### Installation & Execution

1. Clone the repository:

```bash
git clone https://github.com/enrikhazizi/java_project.git
cd java_project
```

2. Compile the source files and run the program:

```powershell
javac *.java
java Menu
```

*(Note: If compiling from the `src/` package structure, compile the `.java` files inside `src/` accordingly.)*

3. **Console Controls / Menu:**
   * Type your name to log in (a new name automatically creates a user).
   * `1` - Post a listing (book, electronics, or furniture).
   * `2` - Browse open listings by type.
   * `3` - Make an offer on a listing.
   * `4` - Accept an offer on your listing.
   * `5` - See your listings and offers.
   * `6` - Switch user.
   * `0` - Exit.

### Input Format & Rules

The program operates interactively in the console with the following key constraints:

```text
CONDITION = NEW | GOOD | WORN     # Affects the item's price factor
WARRANTY_DATE = yyyy-mm-dd        # Required for Electronics listings
PERSISTENCE = In-memory           # Closing the program clears all listings and users
```

## Architecture & UML Diagram

The application is separated into console interface, marketplace operations, and domain model layers:

```mermaid
classDiagram
    direction TD

    class Menu {
        +main(args: String[]) void
        -displayMenu() void
    }

    class Marketplace {
        +createOrGetUser(name: String) User
        +postListing(...) Listing
        +browseOpenListings(type: String) List~Listing~
        +makeOffer(...) Offer
        +acceptOffer(...) void
    }

    class User {
        -name: String
        -listings: List~Listing~
    }

    class Listing {
        <<abstract>>
        -title: String
        -condition: Condition
        -offers: List~Offer~
        +getPriceFactor() double
    }

    class BookListing {
        -author: String
    }

    class ElectronicsListing {
        -warrantyDate: LocalDate
    }

    class FurnitureListing {
        -material: String
    }

    class Offer {
        -buyer: User
        -status: OfferStatus
    }

    class Condition {
        <<enumeration>>
        NEW
        GOOD
        WORN
    }

    class OfferStatus {
        <<enumeration>>
        PENDING
        ACCEPTED
        REJECTED
    }

    Menu --> Marketplace : requests actions
    Menu --> Listing : displays
    Menu --> User : tracks current user

    Marketplace --> User : creates & queries
    Marketplace --> Listing : stores & manages
    Marketplace --> BookListing : constructs
    Marketplace --> ElectronicsListing : constructs
    Marketplace --> FurnitureListing : constructs
    Marketplace --> Offer : creates

    User "1" --> "*" Listing : records
    Listing <|-- BookListing : extends
    Listing <|-- ElectronicsListing : extends
    Listing <|-- FurnitureListing : extends

    Listing --> Condition : uses price factor
    Listing "1" *-- "*" Offer : stores & updates
    Offer --> User : references buyer
    Offer --> OfferStatus : tracks status
```

## Core Features

* **Polymorphic Listings:** Uses an abstract/base `Listing` class extended by `BookListing` (requires an author), `ElectronicsListing` (requires a warranty date), and `FurnitureListing` (requires a material).
* **Condition-Based Pricing:** Uses the `Condition` enum (`NEW`, `GOOD`, `WORN`) to apply a price factor across listings.
* **Offer Lifecycle Management:** Accepting one offer on a listing automatically closes the listing and marks all other offers as declined via `OfferStatus`.
* **Multi-User Session Switching:** Users can log in by name and switch between buyer and seller accounts within the same session.

## Project Structure

The codebase is organized into distinct files/packages representing each role:

| File | Package / Folder | Role |
| :--- | :--- | :--- |
| `Menu.java` | `src/interface/` | Reads console input and prints the menu |
| `Marketplace.java` | `src/interface/` | Handles posting, browsing, offering, and accepting |
| `User.java` | `src/users/` | Represents a student and their listings |
| `Offer.java` | `src/users/` | Represents one buyer's offer |
| `Listing.java` | `src/Listings/` | Shared listing data and offer tracking |
| `BookListing.java` | `src/Listings/` | Book listing (needs an author) |
| `ElectronicsListing.java` | `src/Listings/` | Electronics listing (needs a warranty date) |
| `FurnitureListing.java` | `src/Listings/` | Furniture listing (needs a material) |
| `Condition.java` | `src/enums/` | `NEW`, `GOOD`, `WORN` and price factor |
| `OfferStatus.java` | `src/enums/` | Tracks offer state |

## Team & Project Management

### Roles

| Member | The part they build first |
|--------|---------------------------|
| Enrik Hazizi | Condition, Listing, FurnitureListing, and BookListing, including describe. |
| Martin Shytllari | ElectronicsListing, including the warranty-date rule, and Offer. Accepting one offer closes the listing and turns the other offers down. |
| Rubin Vrapi | User, Marketplace, and the menu, which only reads input and calls Marketplace. |

### Retrospective (What worked well & What could be improved)

* **What worked well:** Separating the domain objects (`Listings`, `users`, `enums`) from the console interface (`Menu`, `Marketplace`) kept the code modular and easy to extend.
* **What could be improved:** Currently, all listings and users remain in memory and are cleared on exit. A future improvement would be adding file persistence (e.g., JSON/CSV or a database) so data survives across sessions.

### Specific Tools Used

* **Java (JDK):** Core programming language and standard library.
* **Git/GitHub:** Version control and feature branching (`main`, `listing`, `rubin-user-menu-marketplace`).
* **Mermaid.js:** UML class diagram visualization.

## Resources & AI Usage

* **References:** Java OOP & Collections Documentation.
* **AI Usage:** *Mainly used in the creation of the README*