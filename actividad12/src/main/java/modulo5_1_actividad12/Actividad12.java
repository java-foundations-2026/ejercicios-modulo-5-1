package modulo5_1_actividad12;

public class Actividad12 {
  public static void main(String[] args) {
    int quantity = 2;
    double price = 3.5;
    String itemName = "cuaderno";
    boolean outOfStock = false;
    // TODO: muestra el estado del carrito.
    
    System.out.println("Control de stock en carrito.");
    System.out.println("----------------------------------");
    //Esta parte es para agregar a una palabra que va a tener varios items y que si tiene 0 no imprima nada
    String agregarS = itemName;
    if(quantity > 1 ) {
    	agregarS = itemName + "s";
    	System.out.println(quantity +" " + agregarS);
    }else if (quantity == 0) {
    	System.out.println("");
    }
    //esto es que si outOfSock es false haga la operacion y que si es true ponga que el articulo este agotado
    if (outOfStock) {
    	System.out.println("El articulo " + itemName + " esta agotado.");
    }
    else if(outOfStock == false){
    	double total = price * quantity;
        System.out.println("Total: "+total + " €");
    }  
  }
}
