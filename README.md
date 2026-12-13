# Student Marketplace

A small console program where students sell used books, electronics, and furniture. Buyers make offers, and a seller accepts one.

## Run

You need Java installed. In the project folder:

```powershell
javac *.java
java Menu
```

`javac` compiles the `.java` files. `java Menu` starts the program.

## How to use it

1. Type your name to log in. A new name creates a user.
2. Choose a menu number:
   - `1` Post a listing (book, electronics, or furniture)
   - `2` Browse open listings by type
   - `3` Make an offer
   - `4` Accept an offer on your listing
   - `5` See your listings and offers
   - `6` Switch user
   - `0` Exit

Condition is `NEW`, `GOOD`, or `WORN`. Electronics needs a warranty date as `yyyy-mm-dd`.

Accepting one offer closes the listing and turns the other offers down.

## Files

| File | Role |
|------|------|
| `Menu.java` | Reads input and prints the menu |
| `Marketplace.java` | Posts, browses, offers, and accepts |
| `User.java` | A student and their listings |
| `Listing.java` | Shared listing data and offers |
| `BookListing.java` | Book listing, needs an author |
| `ElectronicsListing.java` | Electronics listing, needs a warranty date |
| `FurnitureListing.java` | Furniture listing, needs a material |
| `Offer.java` | One buyer's offer |
| `Condition.java` | `NEW`, `GOOD`, `WORN` and a price factor |

Listings stay in memory. Closing the program clears them.
