package devices;

import contracts.Serviceable;   

public class Printer implements Serviceable {
   public void service() {
      System.out.println("Clean rollers and check ink.");
   }
}