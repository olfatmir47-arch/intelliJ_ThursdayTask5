import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Cafe {

   private ArrayList<String>coffeeMenu = new ArrayList<>();

    public ArrayList<String> getCoffeeMenu() {
        return coffeeMenu;
    }

    public void printCoffeeMenu(){
        for(String coffee: coffeeMenu){
            System.out.println(coffee);
        }
    }

    public void loadMenuData(){
        try {
            File file = new File("coffee.txt");
            Scanner scanner = new Scanner(file);
            while(scanner.hasNextLine()){
                String result = scanner.nextLine();
                coffeeMenu.add(result);

            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Filen fandtes ikke");
        }
        }
    }

