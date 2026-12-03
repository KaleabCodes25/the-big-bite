# The Big Bite
A java application that allows customers to build their own choice of sandwich,drink and chips.
<!-- HOW TO USE THIS TEMPLATE
     Save it as README.md at the root of your project, next to pom.xml. Replace every comment like this one
     with your own text; comments do not show on GitHub, so what you leave untouched shows as an empty heading.
     Two sections are optional and say so: Class Diagram, and Data and configuration. When your project does not
     need one, delete the whole section, heading included. Every other section stays. -->

<!-- One sentence under the title: what the app is, for whom.
     Example: A console app that keeps a store's inventory in a csv file and lets a clerk search it. -->

## Description of the Project
This application was made to simulate the experience of going to a deli shop, and ordering a sandwich. Customers can choose
the type of bread,size,toppings and other options to customize their order to their liking. Also they can order custom drinks and chips.
There is even a feature that allows the user to select premade signature sandwich, that could also be customized accordingly.
<!-- Three to five sentences. What the application does, who usesit, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->

## Class Diagram

<!-- OPTIONAL. Only when the project asks for one (Capstone 2 onward). Export the diagram as a PNG into the
     images folder and keep the line below. If your project has no class diagram, delete this whole section,
     heading included. -->

![Class Diagram](images/The%20big%20bite%20draw%20diagram%20bonus.png)

## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example:
     - Shows every product in the store
     - Searches products by name (bonus) -->

- Display the home menu.
- Offer multiple bread choices.
- Offer multiple bread sizes.
- Option to toast sandwich.
- Offer Premium toppings(meat and cheese) with the option for extra portion.
- Offer different Sauces with no charge.
- Offer multiple Regular toppings with no charge.
- Add Drinks to the order.
- Add Chips to the order.
- Display the current order.
- Calculate the total price.
- Save order receipts to receipts folder.
- Offer Signature sandwiches (BLT) and (Philly Cheese Steak).
## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As a customer, I want to see the main menu so that I can choose what to do.
- As a customer, I want to start a new order so that I can begin purchasing items.
- As a customer, I want to see my current order and available options so that I can decide what to add next.
- As a customer, I want to add a sandwich so that I can customize what I want to eat.
- As a customer, I want to add a drink so that I can purchase a beverage.
- As a customer, I want to add chips so that I can purchase a side item.
- As a customer, I want to cancel my order so that I can discard it and return to the home screen.
- As a customer, I want to add multiple products so that I can purchase everything I need in one order.
- As a customer, I want to select my bread so that I can customize my sandwich.
- As a customer, I want to select a sandwich size so that I can choose how large my sandwich should be.
- As a customer, I want to select any number of meats so that I can customize my sandwich.
- As a customer, I want to choose extra portions of meat so that I can have more of my selected meat.
- As a customer, I want to select any number of cheeses so that I can customize my sandwich.
- As a customer, I want to choose extra portions of cheese so that I can have more cheese on my sandwich.
- As a customer, I want to select regular toppings and sauces so that I can further customize my sandwich.
- As a customer, I want to choose whether my sandwich is toasted so that I can have it prepared the way I like.
- As a customer, I want the application to calculate my sandwich price so that I am charged correctly for its size and toppings.
- As a customer, I want to see a description of my sandwich so that I can verify its ingredients and customization.
- As a customer, I want to review my order before confirming it so that I can verify all the products and their prices.
- As a customer, I want to confirm or cancel my order so that I can decide whether to complete my purchase.
- As a customer, I want my confirmed order saved as a receipt so that I have a record of my purchase.
- As a customer, I want to select a BLT so that I can order a sandwich with its regular ingredients.
- As a customer, I want to select a Philly Cheese Steak so that I can order its regular ingredients.
- As a customer, I want to customize my toppings, meats, cheeses and sauces on the signature sandwich, so that my sandwich is made exactly the way I like it.


## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

### Data and configuration

<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->

- "yyyyMMdd-HHmmss.txt" is created by the program at the project root, in receipts, on the first run.

## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

MainMenu![MainMenu](images/MainMenu.gif)

Feature![Feature](images/Feature.gif))

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java
public int pickNumber(int min, int max) {
        while (true) {
            try {
                String text = scanner.nextLine().trim();
                int num = Integer.parseInt(text);
                if (num >= min && num <= max) {
                    return num;
                }
            } catch (NumberFormatException e) {
                System.err.println("Pick available numbers only!!" + e.getMessage());
            }
            System.out.println("Try again please! ");
        }
    }
```
I chose this piece of code because, the versatility to be used in multiple places throughout the 
project and also makes the code more organized.
## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- Handle more exceptions.
- Improve the interface.
- Add a class for handling colors.

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- ANSI Escape Codes.
- textKool.com https://textkool.com

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Kaleab Tsegaye**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Raymond Maroun for providing guidance and support.
