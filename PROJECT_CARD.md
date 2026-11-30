# Project card

## Team

Team name:

| Name | GitHub username |
|------|-----------------|
| Enrik Hazizi | enrikhazizi |
| Martin Shytllari | m4rtin004 |
| Rubin Vrapi | Rubin-hub |

Repository: https://github.com/enrikhazizi/Java_project

## The idea

What the program does, in two sentences:

Students sell used books, electronics, and furniture to each other. Buyers make offers, and sellers accept one.

Who uses it, and what they want to get done:

A seller wants to post a listing and accept one offer. A buyer wants to browse by type and make an offer.

## Classes

Four to eight classes. Leave out the console class and main.

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| Marketplace | The object the menu uses to post, browse, offer, and accept. |
| User | A student who holds their own listings. |
| Listing | Abstract item for sale. It holds the offers made on it. |
| BookListing | A book listing. It describes itself in its own way and has its own rule. |
| ElectronicsListing | An electronics listing. It describes itself in its own way and needs a warranty date. |
| FurnitureListing | A furniture listing. It describes itself in its own way and has its own rule. |
| Offer | One buyer's offer on one listing. |

## Relationships

- Hierarchy: abstract class Listing with subclasses BookListing, ElectronicsListing, and FurnitureListing.
  The method each subclass does differently: describe. Each subclass also has its own rule, such as electronics needing a warranty date.
- Owns a list: Listing holds a list of Offer. User holds a list of Listing. Accepting one offer must close the listing and turn down the others, which is a rule for more than one object.
- Enum: Condition with the constants NEW, GOOD, and WORN, each carrying a suggested price factor.

## Menu

At least four actions:

1. Post a listing.
2. Browse by type.
3. Make an offer.
4. Accept an offer.
5. My listings and offers.

## Sprint 2

What the finished program will do that this version will not, in one sentence:

Search and filter with streams, save to a file, test the offer rules, and show a window with photos of the listings.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Enrik Hazizi | Condition, Listing, FurnitureListing, and BookListing, including describe. |
| Martin Shytllari | ElectronicsListing, including the warranty-date rule, and Offer. Accepting one offer closes the listing and turns the other offers down. |
| Rubin Vrapi | User, Marketplace, and the menu, which only reads input and calls Marketplace. |
