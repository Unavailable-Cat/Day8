
import java.util.ArrayList;
import java.util.List;

class MenuItem{
    private int itemId;
    private String itemName;
    private String category;
    private double price;

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public MenuItem(int itemId, String itemName, String category, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
    }

    @Override
    public String toString() {
        return "itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price ;

    }
}

public class Task2 {
    public static void main(String[] args) {
        List<MenuItem> items=new ArrayList<>();

        items.add(new MenuItem(201, "Paneer Tikka", "Starter", 240.0));
        items.add(new MenuItem(202, "Chicken Spring Rolls", "Starter", 180.0));
        items.add(new MenuItem(203, "Butter Chicken", "Main Course", 380.0));
        items.add(new MenuItem(204, "Dal Makhani", "Main Course", 290.0));
        items.add(new MenuItem(205, "Veg Hakka Noodles", "Main Course", 220.0));
        items.add(new MenuItem(206, "Chocolate Brownie", "Dessert", 150.0));
        items.add(new MenuItem(207, "Gulab Jamun", "Dessert", 80.0));
        items.add(new MenuItem(208, "Virgin Mojito", "Beverage", 120.0));
        items.add(new MenuItem(209, "Masala Chai", "Beverage", 40.0));
        items.add(new MenuItem(210, "Garlic Naan", "Main Course", 60.0));

        System.out.println("Here's all the items in menu");

        for (MenuItem item:items){
            System.out.println(item);
        }

        System.out.println();
        System.out.println("now items less than 300");

        for (MenuItem item:items){
            if(item.getPrice()<300){
                System.out.println(item);
            }
        }
        System.out.println();
        System.out.println("All names converted to UpperCase");

        items=items.stream().map(item->{
            item.setItemName(item.getItemName().toUpperCase());
            return item;
        }).toList();

        for (MenuItem item:items){
            System.out.println(item);
        }

        System.out.println();
        System.out.println("the total number of items are "+items.size());

        MenuItem expensiveItem=items.get(0);
        for (MenuItem item:items){
            if(item.getPrice()>expensiveItem.getPrice()){
                expensiveItem=item;
            }
        }
        
        System.out.println();
        System.out.println("the most expensive item is "+expensiveItem.getItemName());



    }
}
