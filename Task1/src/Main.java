import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>();
             customers.add(new Customer("olli", "Mirdadi", "ConorRaiden"));
             customers.add(new Customer("Søren", "Jensen", "HappySmile"));

             printCustomers(customers);
    }
    public static void printCustomers(ArrayList<Customer> customers) {
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

}
