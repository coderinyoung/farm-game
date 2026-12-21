import java.util.ArrayList;
import java.util.Scanner;

import javax.print.DocFlavor.STRING;

public class Main {

    public static void main(String[] args) {

        boolean gameState = true;

        // Intializes an instance Farm Class
        Farm farm = new Farm();

        // Intializes all crop objects
        Crop tomato = new Crop("tomato");
        Crop lettuce = new Crop("lettuce", 4, 4, 10);
        Crop basil = new Crop("basil", 3, 3, 8);

        System.out.println(
                "Welcome to the farm, In this game, you're a farmer with the goal to make the most money buying, growing and selling crops");
        System.out.println("You start from humble beginnings you have $20 to buy the seeds you need");

        // Accepts user selection
        Scanner input = new Scanner(System.in);

        // Loops through game
        while (gameState) {

            // Displays Game Menu
            System.out.println(String.format("\nWelcome to Day %d", farm.getDays()));
            System.out.println(String.format("Bank Account: %.2f", farm.getMoney()));

            System.out.println("1. Plant Seeds");
            System.out.println("2. Water Plant");
            System.out.println("3. Harvest crop");
            System.out.println("4. Display Planted Crops");
            System.out.println("5. Skip to next day");
            System.out.println("6. End Game");

            System.out.println("Enter Selection:");

            int user = readNumber(input);

            // Checks if selection is valid
            if (user < 1 || user > 6) {
                System.out.println("Please enter a value from  1 - 6");
                continue;
            }

            // Checks the users selections and calls the needed function from the class
            switch (user) {
                case 1:
                    System.out.println("Selection:");
                    System.out.println("1. " + tomato);
                    System.out.println("2. " + lettuce);
                    System.out.println("3 ." + basil);
                    System.out.println("Enter Selection (1 - 3): ");

                    int slct = readNumber(input);
                   
                    switch (slct) {
                        case 1:
                            farm.plantSeeds(new Crop("tomato"));
                            break;
                        case 2:
                            farm.plantSeeds(new Crop("lettuce", 4, 4, 10));
                            break;
                        case 3:
                            farm.plantSeeds(new Crop("basil", 3, 3, 8));
                            break;
                    }
                    System.out.println("Planted Crops:");
                    PlantedCrops(farm.sortPlants());

                    break;
                case 2:
                    System.out.println("Planted Crops:");
                    PlantedCrops(farm.sortPlants());

                    System.out.println("\nEnter the index plant: ");
                    int wslct = readNumber(input);

                    farm.water(wslct - 1);

                    System.out.println("Planted Crops:");
                    PlantedCrops(farm.sortPlants());
                    break;
                case 3:
                    System.out.println("Planted Crops:");
                    PlantedCrops(farm.sortPlants());

                    System.out.println("\nEnter the index plant: ");
                    int hslct = readNumber(input);

                    farm.harvestPlants(hslct - 1);

                    System.out.println("Planted Crops:");
                    PlantedCrops(farm.sortPlants());
                    break;
                case 4:
                    System.out.println("Planted Crops:");
                    PlantedCrops(farm.sortPlants());
                    break;

                case 5:
                    farm.nextDay();
                    break;
                case 6:
                    gameState = false;
                    break;

            }
        }

    }

    // Function to help display the crops in the array
    public static void PlantedCrops(ArrayList<Plant> plants) {
        for (int num = 0; num < plants.size(); num++) {
            Plant i = plants.get(num);
            System.out.println(String.format("%d. %s (%d/%d) | Watered: %b",  num + 1, i.getName(),
                    i.getCurrentGrowth(), i.getDaysToGrow(), i.getWaterStatus()));
        }

    }

    public static int readNumber(Scanner input) {
    while (!input.hasNextInt()) {
        System.out.println("Please enter a number");
        input.next();
    }
    return input.nextInt();
}
}
