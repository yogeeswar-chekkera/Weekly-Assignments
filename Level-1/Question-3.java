public class KmToMiles {
    public static void main(String[] args) {
        // Given distance in kilometers
        double km = 10.8;
        
        // Conversion factor
        double milesPerKm = 1.6;
        
        // Convert km to miles
        double miles = km * milesPerKm;
        
        // Display result
        System.out.println("The distance " + km + " km in miles is " + miles);
    }
}
