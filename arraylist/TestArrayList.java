package arraylist;
import shapes.geometricshapes.*;


import java.util.ArrayList;

public class TestArrayList {
    public static void main(String[] args) {

        // Create a list to store cities
        ArrayList<String> cityList = new ArrayList<>();

        // Add some cities
        cityList.add("London");
        cityList.add("Denver");
        cityList.add("Paris");
        cityList.add("Miami");
        cityList.add("Seoul");
        cityList.add("Tokyo");
        cityList.add("Chowk Qureshi");
        cityList.add("Home Sweet Home");

        System.out.println("List size? " + cityList.size() + "\n-----------------------------------");
        System.out.println("Is Miami in the list? " + cityList.contains("Miami"));// Contains Method Used
        System.out.println("The location of Denver in the list? " + cityList.indexOf("Denver"));
        System.out.println("Is the list empty? " + cityList.isEmpty());

        // Insert city at index 2
        cityList.add(7, "Multan");

        // Remove by value
        cityList.remove("Tokyo");

        // Remove by index
        cityList.remove(3);

        // Print list
        System.out.println(cityList.toString());

        // Print in reverse
        for (int i = cityList.size() - 1; i >= 0; i--)
            System.out.print(cityList.get(i) + " "); // Traditional for loop Way
        System.out.println();

        // Create list of circles
        ArrayList<Circle> list = new ArrayList<>();
        list.add(new Circle(2));
        list.add(new Circle(3));

        System.out.println("The area of the circle? " + list.get(1).getArea());
    }
}