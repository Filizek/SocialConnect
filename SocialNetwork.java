import java.util.ArrayList;
public class SocialNetwork {
    // Attributes
    private String networkName;
    private ArrayList<Profile> users;

    // Constructor
    public SocialNetwork(String networkName) {
        this.networkName = networkName;
        this.users = new ArrayList<>();
    }

    // Getters
    public String getNetworkName() {
        return networkName;
    }

    public ArrayList<Profile> getUsers() {
        return users;
    }

    // Setters
    public void setNetworkName(String networkName) {
        this.networkName = networkName;
    }

    public void setUsers(ArrayList<Profile> users) {
        this.users = users;
    }

    // Methods
    public void addUser(Profile user) {
        users.add(user);
    }

    public void displayNetworkInfo() {
        System.out.println("Network: " + networkName);
        System.out.println("Total users: " + users.size());
    }
}
