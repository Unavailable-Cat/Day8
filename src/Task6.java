
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Task6 {
    public static void main(String[] args) {
        List<Restaurant> restaurants=new ArrayList<>();

        restaurants.add(new Restaurant(101, "The Spice Route", 4.5, "Delhi"));
        restaurants.add(new Restaurant(102, "Barbeque Nation", 4.2, "Mumbai"));
        restaurants.add(new Restaurant(103, "Paradise Biryani", 4.0, "Hyderabad"));
        restaurants.add(new Restaurant(104, "Truffles", 4.4, "Bangalore"));
        restaurants.add(new Restaurant(105, "Glenary's", 4.6, "Darjeeling"));
        restaurants.add(new Restaurant(106, "Peter Cat", 4.8, "Kolkata"));
        restaurants.add(new Restaurant(107, "Shree Thaker Bhojanalay", 3.8, "Mumbai"));
        restaurants.add(new Restaurant(108, "Karim's", 4.1, "Delhi"));
        restaurants.add(new Restaurant(109, "MTR (Mavalli Tiffin Room)", 3.6, "Bangalore"));
        restaurants.add(new Restaurant(110, "Choti Wala", 3.9, "Rishikesh"));

        restaurants=restaurants.stream().sorted(Comparator.comparing(Restaurant::getRating)).toList();
        restaurants.forEach(System.out::println);
    }
}
