import java.util.Scanner;
class Video {
    private String videoName;
    private boolean checkout;
    private int rating;
    public Video(String name) {
        this.videoName = name;
        this.checkout = false;
        this.rating = 0;
    }
    public String getName() {
        return videoName;
    }
    public void doCheckout() {
        checkout = true;
    }

    public void doReturn() {
        checkout = false;
    }
    public void receiveRating(int rating) {
        this.rating = rating;
    }
    public int getRating() {
        return rating;
    }
    public boolean getCheckout() {
        return checkout;
    }
}
class VideoStore {
    private Video[] store;
    private int videoCount;
    public VideoStore() {
        store = new Video[10];
        videoCount = 0;
    }
    public void addVideo(String name) {
        if (videoCount >= store.length) {
            Video[] newStore = new Video[store.length * 2];
            System.arraycopy(store, 0, newStore, 0, store.length);
            store = newStore;
        }
        store[videoCount] = new Video(name);
        videoCount++;
    }
    public void doCheckout(String name) {
        Video video = findVideo(name);
        if (video != null) {
            video.doCheckout();
        }
    }
    public void doReturn(String name) {
        Video video = findVideo(name);
        if (video != null) {
            video.doReturn();
        }
    }
    public void receiveRating(String name, int rating) {
        Video video = findVideo(name);
        if (video != null) {
            video.receiveRating(rating);
        }
    }
    public void listInventory() {
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-20s | %-16s | %s\n", "Video Name", "Checkout Status", "Rating");
        for (int i = 0; i < videoCount; i++) {
            Video video = store[i];
            String status = video.getCheckout() ? "true" : "false";
            System.out.printf("%-20s | %-16s | %d\n", video.getName(), status, video.getRating());
        }
        System.out.println("--------------------------------------------------------");
    }
    private Video findVideo(String name) {
        for (int i = 0; i < videoCount; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                return store[i];
            }
        }
        System.out.println("Video \"" + name + "\" not found in the inventory.");
        return null;
    }
}
public class VideoLauncher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VideoStore videoStore = new VideoStore();
        int choice;
        do {
            System.out.println("MAIN MENU");
            System.out.println("=========");
            System.out.println("1. Add Videos:");
            System.out.println("2. Check Out Video:");
            System.out.println("3. Return Video:");
            System.out.println("4. Receive Rating:");
            System.out.println("5. List Inventory:");
            System.out.println("6. Exit:");
            System.out.print("Enter your choice (1..6): ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter the name of the video you want to add: ");
                    String videoName = scanner.nextLine();
                    videoStore.addVideo(videoName);
                    System.out.println("Video \"" + videoName + "\" added successfully.");
                    break;
                    
                case 2:
                    System.out.print("Enter the name of the video you want to check out: ");
                    String checkoutName = scanner.nextLine();
                    videoStore.doCheckout(checkoutName);
                    System.out.println("Video \"" + checkoutName + "\" checked out successfully.");
                    break;
                    
                case 3:
                    System.out.print("Enter the name of the video you want to Return: ");
                    String returnName = scanner.nextLine();
                    videoStore.doReturn(returnName);
                    System.out.println("Video \"" + returnName + "\" returned successfully.");
                    break;
                    
                case 4:
                    System.out.print("Enter the name of the video you want to Rate: ");
                    String rateName = scanner.nextLine();
                    System.out.print("Enter the rating for this video: ");
                    int rating = scanner.nextInt();
                    scanner.nextLine();
                    videoStore.receiveRating(rateName, rating);
                    System.out.println("Rating \"" + rating + "\" has been mapped to the Video \"" + rateName + "\".");
                    break;
                    
                case 5:
                    videoStore.listInventory();
                    break;
                    
                case 6:
                    System.out.println("Exiting...!! Thanks for using the application.");
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
            
            System.out.println();
        } while (choice != 6);
        
        scanner.close();
    }
}