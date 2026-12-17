public class Profile {
    // Attributes
    private String username;
    private String fullName;
    private int age;
    private int followersCount;

    // Constructor
    public Profile(String username, String fullName, int age, int followersCount) {
        this.username = username;
        this.fullName = fullName;
        this.age = age;
        this.followersCount = followersCount;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public int getFollowersCount() {
        return followersCount;
    }

    // Setters
    public void setUsername(String username) {
        this.username = username;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setFollowersCount(int followersCount) {
        this.followersCount = followersCount;
    }

    // Method
    public void displayInfo() {
        System.out.println("Username: " + username);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Followers: " + followersCount);
    }
}