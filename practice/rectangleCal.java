//3. **Rectangle Calculation:** Declare two variables for length and breadth. Calculate
//  and display the area and perimeter of a rectangle.

public class rectangleCal {

    public static void main( String[] args ) {

        double Length = 6.5 ;
        Double Breath = 4.5;

        Double  area = Length * Breath;
        Double perimeter = 2 * (Length + Breath);

        System.out.println("Area of the rectangle: " + area);
        System.out.println("Perimeter of the rectangle: " + perimeter);
    }
}