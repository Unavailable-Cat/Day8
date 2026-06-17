	
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class RestaurantSearch{

    public Optional<Restaurant> searchByName(List<Restaurant> restaurants,String name){
        return restaurants.stream().filter(restaurant -> restaurant.getRestaurantName().equalsIgnoreCase(name)).findAny();
    }
}

public class Task5{
    public static void main(String[] args) {
        List<Restaurant> restaurants=new ArrayList<>();
        RestaurantSearch search=new RestaurantSearch();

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

        Optional<Restaurant> search1=search.searchByName(restaurants,"Choti Wala");
        Optional<Restaurant> search2=search.searchByName(restaurants,"Tom's HotDog");

        if (search1.isEmpty()){
            System.out.println("Not Found");
        }
        else {
            System.out.println(search1.get());
        }

        if (search2.isEmpty()){
            System.out.println("Not Found");
        }
        else {
            System.out.println(search2.get());
        }

    }
}
