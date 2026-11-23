# Restaurant project

My program asks you for information about a restaurant, saves it, and prints it out.

## What I added and why

1. I added a `name` field so you can tell which restaurant the information belongs to. I updated the constructor to take the name along with the other details. All the fields are private, so I use getters to read them and setters to change them.
2. I added `toString()` so the restaurant's information prints with a label for each field on its own line. This makes the output easier to read.
3. In `Main`, I used `Scanner` to ask for the name, wait time, rating, price range, and hours open. Each question has an example so you know what to type. The wait time and rating need to be whole numbers.
4. I used the answers to create a `Restaurant` object. This keeps all the information about that restaurant together.
5. I created an `ArrayList<Restaurant>` and added the object to it. Right now the list only has one restaurant, but it can hold more if I add that option later.

## How to run it

From this folder, run `javac Main.java Restaurant.java`, then run `java Main`.

When the program asks, you can try these answers:

- Name: Ani's Restaurant
- Wait time: 30
- Rating: 5
- Price range: $55 - $85
- Hours open: Mon-Fri 10am-11pm, Sat-Sun closed

After you answer all five questions, the program prints the restaurant's information.
