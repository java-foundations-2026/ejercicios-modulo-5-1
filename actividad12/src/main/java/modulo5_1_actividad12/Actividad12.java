package modulo5_1_actividad12;

public class Actividad12 {
  public static void main(String[] args) {
    int quantity = 2;
    double price = 3.5;
    String itemName = "cuadernos";
    boolean outOfStock = false;
    // TODO: muestra el estado del carrito.
    if (quantity > 0) {
    System.out.println(quantity + " " + itemName );
    System.out.println("Total: " + price * quantity);
    }else {
    	 System.out.println(outOfStock);
    }
  }
}
