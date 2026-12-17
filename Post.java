public class Post {
    // Attributes
    private int postId;
    private String content;
    private int likesCount;
    private Profile author;

    // Constructor
    public Post(int postId, String content, int likesCount, Profile author) {
        this.postId = postId;
        this.content = content;
        this.likesCount = likesCount;
        this.author = author;
    }

    // Getters
    public int getPostId() {
        return postId;
    }

    public String getContent() {
        return content;
    }

    public int getLikesCount() {
        return likesCount;
    }

    public Profile getAuthor() {
        return author;
    }

    // Setters
    public void setPostId(int postId) {
        this.postId = postId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setLikesCount(int likesCount) {
        this.likesCount = likesCount;
    }

    public void setAuthor(Profile author) {
        this.author = author;
    }

    // Method
    public void like() {
        likesCount++;
    }

    public void displayPost() {
        System.out.println("Post ID: " + postId);
        System.out.println("Content: " + content);
        System.out.println("Likes: " + likesCount);
        System.out.println("Author: " + author.getUsername());
    }
}
