import java.util.Random;

public class RainfallReport {

    public static void main(String[] args) {

        Random random = new Random();
        int[] rainfall = new int[30];
        int total = 0;
        int wetDays = 0;
        for (int i = 0; i < rainfall.length; i++) {
            rainfall[i] = random.nextInt(61); // range required
            total += rainfall[i];
            if (rainfall[i] > 30) {
                wetDays++;
            }
        }
        double average = (double) total / rainfall.length;
        System.out.println("Total Monthly Rainfall: " + total + " mm");
        System.out.println("Average Daily Rainfall: " + average + " mm");
        System.out.println("Number of Wet Days: " + wetDays);
        if (total <= 300) {
            System.out.println("Month Classification: Dry");
        } else if (total < 600) {
            System.out.println("Month Classification: Normal");
        } else {
            System.out.println("Month Classification: Flood-risk");
        }
    }
}
