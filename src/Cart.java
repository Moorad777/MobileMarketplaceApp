import java.util.LinkedList;
import java.util.List;

public class Cart {

   private List<Item> cart = new LinkedList<>();

   void addItem(Item item) { cart.add(item); }

    void deleteItem(int id) { cart.removeIf(item -> item.getID() == id);}

    void listCart() { cart.forEach(System.out::println); }

}
