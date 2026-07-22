package modulo5_1_actividad12;

public class Actividad12 {
  public static void main(String[] args) {
    int quantity = 2;
    double price = 3.5;
    String itemName = "cuaderno";
    boolean outOfStock = false;
    // TODO: muestra el estado del carrito.
    
    if (!outOfStock) {
        if (quantity > 1) {
            System.out.println(quantity + " " + itemName + "s");
        } else {
            System.out.println(quantity + " " + itemName);
        }

        double total = price * quantity;
        System.out.println("Total: " + total);
    } else {
        System.out.println("Sin stock");
    }
  }
}
