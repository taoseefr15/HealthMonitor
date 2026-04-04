# HealthMonitor
Build something new 

public class HeartRateCheck {
    
    public static void main(String[] args) {
        int heartRates[] = {72, 75, 78, 90, 110, 85, 80};
        int n = heartRates.length;

        int sum = 0;
        int max = heartRates[0];
        int min = heartRates[0];
        boolean alert = false;

        // Traverse array
        for (int i = 0; i < n; i++) {
            sum += heartRates[i];

            if (heartRates[i] > max) {
                max = heartRates[i];
            }
            if (heartRates[i] < min) {
                min = heartRates[i];
            }
            if (heartRates[i] > 100) {
                alert = true;
            }
        }

        double average = (double) sum / n;

        System.out.println("Average Heart Rate = " + average);
        System.out.println("Highest = " + max);
        System.out.println("Lowest = " + min);

        if (alert) {
            System.out.println("⚠ Emergency: Heart rate went above 100!");
        } else {
            System.out.println("No Emergency: Heart rate normal.");
        }
    }
}
