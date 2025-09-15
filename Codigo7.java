import java.util.HashMap;
import java.util.Scanner;

public class Codigo7 {

	public static void main(String[] args) {//se agrega clase main
		Scanner s = new Scanner(System.in);//se importa scanner
		//se importa HashMap y se cambian los valores a String
		//ca se cambia a capitales
	    HashMap<String, String> capitales = new HashMap<>();
	    capitales.put("Canadá", "Otawwa");
	    capitales.put("Estados Unidos", "Washington DC");
	    capitales.put("México", "México DF");
	    capitales.put("Belice", "Belmopán");
	    capitales.put("Costa rica", "San José");
	    capitales.put("El Salvador", "San Salvador");//Se agrega capital de El Salvador
	    capitales.put("Guatemala", "Ciudad de Guatemala");
	    capitales.put("Honduras", "Tegucigalpa");
	    capitales.put("Nicaragua", "Managua");
	    capitales.put("Panamá", "Panamá");
	   
	    String c = "";//se agrega r a String
	    do {
	      System.out.print("Escribe el nombre de un país y te diré su capital: ");//se cambia in por out
	      c = s.nextLine();//se cambia a nextline
	      
	      if (!c.equals("salir")) {//se corrige a equals
	        if (capitales.containsKey(c)) {//ca se cambia a capitales y se cambia a containskey para verificar si existe el país
	          System.out.print("La capital de " + c);//se agrega .out
	          System.out.println(" es " + capitales.get(c));//ca se cambia a capitales y put lo cambiamos a get ya que vamos a obtener el valor
	        } else {
	          System.out.print("No conozco la respuesta ");
	          System.out.print("¿cuál es la capital de " + c + "?: ");
	          
	          String nuevacapital = s.nextLine();//Usamos un nombre diferente para la capital que ingrese el usuario
	          capitales.put(c, nuevacapital);
	          System.out.println("Gracias por enseñarme nuevas capitales");
	        }
	      }
	    } while (!c.equals("salir"));//falta una h en while y un paréntesis de cierre

	}//main

}//class
