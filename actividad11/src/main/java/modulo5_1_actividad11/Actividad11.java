package modulo5_1_actividad11;

public class Actividad11 {
  public static void main(String[] args) {
    double temperature = 30.5;
    // TODO: calcula forecast.
    
    String forecast;

    if (temperature <= 32) {
      forecast = "SNOW";
      
    } else {
      forecast = "NO SNOW";
    }

    System.out.println("Forecast: " + forecast);
    
  }
}
