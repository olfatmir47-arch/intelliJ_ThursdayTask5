import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
   Cafe cafe = new Cafe();
   cafe.loadMenuData();

        ArrayList<String>coffeeList = new ArrayList<>();
        coffeeList = cafe.getCoffeeMenu();
        for(String coffee: coffeeList){
            System.out.println(coffee);
        }


    }
}

