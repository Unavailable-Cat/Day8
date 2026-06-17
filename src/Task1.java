
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Restaurant {
    private int restaurantId;
    private String restaurantName;
    private double rating;
    private String city;

    public Restaurant(int restaurantId, String restaurantName, double rating, String city) {
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.rating = rating;
        this.city = city;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return  "restaurantId=" + restaurantId +
                ", restaurantName='" + restaurantName + '\'' +
                ", rating=" + rating +
                ", city='" + city + '\'';
    }
}

public class Task1{
    public static void main(String[] args) {
        List<Restaurant> restaurants=new ArrayList<>();

        Comparator<Restaurant> comparator=new Comparator<Restaurant>() {
            @Override
            public int compare(Restaurant r1, Restaurant r2) {
                if(r1.getRating()>r2.getRating()){
                    return -1;
                }
                else return 1;
            }
        };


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
        
         for (Restaurant restaurant:restaurants){
             System.out.println(restaurant);
         }

         List<Restaurant> filteredRestaurants=restaurants.stream().filter(restaurant -> {
             if(restaurant.getRating()>4.0)
                 return true;
             return false;
         }).toList();

        System.out.println();
        System.out.println("now Restaurants greater than 4.0 rating");
        System.out.println();

        for (Restaurant restaurant:filteredRestaurants){
            System.out.println(restaurant);
        }

        Collections.sort(restaurants,comparator);

        System.out.println();
        System.out.println("now Restaurants in descending order of rating");
        System.out.println();
        
        for (Restaurant restaurant:restaurants){
            System.out.println(restaurant);
        }
    }
}