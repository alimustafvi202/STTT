public class PackageDimensionFinder {
    public static void main(String[] args) {
        double length = 20.5;  // in cm
        double width = 15.0;
        double height = 10.0;

        double volume = length * width * height;

        System.out.println("Package Dimensions:");
        System.out.println("Length: " + length + " cm");
        System.out.println("Width: " + width + " cm");
        System.out.println("Height: " + height + " cm");
        System.out.println("Calculated Volume: " + volume + " cubic cm");
    }
}
