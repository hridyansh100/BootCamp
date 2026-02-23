package Static_Variables;

public class Static {
    private static int radius;
    private static final double pt = 3.14;

    public static void main(String[] args) {
        radius = 3;
        System.out.println("Circumference of a circle is: " + 2 * pt * radius);
    }
}