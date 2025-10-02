
public class Customer {
    private String firstName;
    private String lastName;
    private String userName;
    private int id;
    private static int counter;

    public Customer(String firstName, String lastName, String userName){
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        counter++;
        this.id = counter;

    }
    public String toString(){
        return "fornavn: " + firstName + " efternavn: " + lastName
                + " username " + userName + "userId: " + id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String newFirstName){
        firstName = newFirstName;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String newLastName){
        lastName = newLastName;
    }

    public String getUserName() {
        return userName;
    }
    public void setUserName(String newUserName){
        userName = newUserName;
    }
    public int getId() {
        return id;
    }
    public void setId(int newId){
        id = newId;
    }

}
