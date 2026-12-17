public class Main {
    public static void main(String[] args) {

        // Create users
        Profile user1 = new Profile("diana", "Diana", 18, 250);
        Profile user2 = new Profile("alex", "Alex", 20, 180);
        Profile user3 = new Profile("sara", "Sara", 19, 300);

        // Create social network
        SocialNetwork network = new SocialNetwork("SocialConnect");

        // Add users
        network.addUser(user1);
        network.addUser(user2);
        network.addUser(user3);

        // Display network information
        System.out.println("===== SOCIALCONNECT =====");
        network.displayNetworkInfo();

        // Display user information
        System.out.println("\n===== USER PROFILES =====");

        user1.displayInfo();
        System.out.println();

        user2.displayInfo();
        System.out.println();

        user3.displayInfo();

        // Create posts
        Post post1 = new Post(1, "Hello everyone!", 150, user1);
        Post post2 = new Post(2, "My first post!", 200, user2);

        // Display posts
        System.out.println("\n===== POSTS =====");

        post1.displayPost();
        System.out.println();

        post2.displayPost();

        // Add a like
        post1.like();

        System.out.println("\n===== AFTER LIKING =====");
        post1.displayPost();

        // Compare users
        System.out.println("\n===== USER COMPARISON =====");

        if (user1.getFollowersCount() > user2.getFollowersCount()) {
            System.out.println("Diana has more followers.");
        } else {
            System.out.println("Alex has more followers.");
        }

        // Compare posts
        System.out.println("\n===== POST COMPARISON =====");

        if (post1.getLikesCount() > post2.getLikesCount()) {
            System.out.println("Post 1 has more likes.");
        } else if (post1.getLikesCount() < post2.getLikesCount()) {
            System.out.println("Post 2 has more likes.");
        } else {
            System.out.println("Both posts have the same number of likes.");
        }
    }
}