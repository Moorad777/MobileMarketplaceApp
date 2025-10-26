//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Item phone = new Electronics(11, "Iphone", "17",2000);
        Item tv = new Electronics(22,"LG","LED",1500);
        Item jacket = new Cloth(33, "Armani", 56, 180);
        Item bot = new Cloth(44, "MEXX", 44, 210);

        Cart cart = new Cart();
        cart.addItem(phone);
        cart.addItem(tv);
        cart.addItem(jacket);
        cart.addItem(bot);

        cart.listCart();

    }
}