package ec.edu.epn.poo.lab3;
 
import java.util.Locale;
import java.util.Scanner;
 
public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        final double IVA = 0.15;
 
        // Catálogo en arreglos paralelos (solución provisional: ver Semana 4)
        String[] nombres = {"Cuaderno", "Esfero", "Borrador", "Regla", "Carpeta"};
        double[] precios = {2.50, 0.75, 0.40, 1.20, 3.10};
        int[] stock = {10, 50, 30, 0, 8};
        int[] carrito = new int[nombres.length];   // unidades compradas
        //new	Crea un nuevo objeto, en este caso un arreglo
        
        //para ingreso del opcdigo de producto
        int codigo;
        // seleccion dew cantidad de productos a comprar
        int cantidad = 0;
 
        int opcion;
        do {
            System.out.println();
            System.out.println("=== CAJA REGISTRADORA ===");
            System.out.println("1. Ver catálogo");
            System.out.println("2. Agregar producto");
            System.out.println("3. Ver recibo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            // TODO 1: validar que la opción sea un entero (Parte IV)
            opcion = sc.nextInt();
 
            switch (opcion) {
                case 1 -> {
                    // TODO 2: mostrar código, nombre, precio y stock (Parte V)
                	System.out.printf("%-4s %-10s %7s %6s%n","Cod","Producto","Precio","Stock");
                	for(int i = 0; i < nombres.length; i++) {
                		System.out.printf(Locale.US,"%-4d %-10s %7.2f %6d%n",
                				i+1, nombres[i], precios[i], stock[i]);
                	}
                }
                case 2 -> {
                    // TODO 3: pedir el código (1 a nombres.length) y validarlo:
                    //         entero y dentro del rango (Parte IV)
                	do {
                		System.out.println("Codigo (1 a " + nombres.length + "):");
                		while(!sc.hasNextInt()) {
                			//sc.hasNextInt()
                        	//Comprueba si el siguiente dato disponible puede interpretarse 
                        	//como un entero de tipo int.
                			System.out.println("No es un entero. Codigo (1 a "+ nombres.length +"):");
                			sc.next(); //descarta el token invalido
                		}
                		codigo = sc.nextInt();
                		if(codigo < 1 || codigo > nombres.length) {
                			System.out.println("Fuera de rango.");
                		}
                	} while(codigo < 1 || codigo > nombres.length);
                	System.out.println("Codigo aceptado: " + codigo);
                	
                	
                    // TODO 4: pedir la cantidad (> 0). Si hay stock suficiente,
                    //         sumarla a carrito[] y restarla de stock[];
                    //         si no, mostrar "Stock insuficiente (disponible: N)"
                	do {
                		System.out.print("Cantidad: ");
                		while(!sc.hasNextInt()) {
                			//sc.hasNextInt()
                        	//Comprueba si el siguiente dato disponible puede interpretarse 
                        	//como un entero de tipo int.
                			System.out.println("No es un entero. Cantidad: ");
                			sc.next(); //descarta el token invalido
                		}
                		cantidad = sc.nextInt();
                		if(cantidad < 0) {
                			System.out.println("Cantidad no valida.");
                		}
                	} while(cantidad < 0);
                	System.out.println("Cantidad : " + cantidad);
                	
                	if (stock[codigo -1] >= cantidad) {
                	    System.out.println("Agregado: " + cantidad + " x " + nombres[codigo -1]);
                	    stock[codigo -1] -= cantidad;
                	    carrito[codigo -1] = cantidad;
                	} else {
                	    System.out.println("Stock insuficiente (disponible: " + stock[codigo -1]);
                	}
                }
                case 3 -> {
                    // TODO 5: recorrer el carrito, mostrar las filas con
                    //         cantidad > 0 y acumular el subtotal (Parte V)
                	double subT = 0.0;
                	System.out.println("-------------- RECIBO --------------");
                	for(int j = 0; j < nombres.length; j++) {
                		if (carrito[j] != 0) {
                		    System.out.printf(Locale.US, "%-9s   %3d x %6.2f   %9.2f%n"
                		    		,nombres[j], carrito[j], precios[j],precios[j]*carrito[j] );
                		    subT += carrito[j]*precios[j];
                		}
                	}
                    // TODO 6: descuento por monto (Parte III), IVA 15 % sobre
                    //         (subtotal - descuento) y resumen con printf}
                	System.out.println("------------------------------------");
                	System.out.printf(Locale.US,"%-26s %9.2f%n", "Subtotal", subT);
                	System.out.printf(Locale.US,"%-26s %9.2f%n", "Descuento", 0.0);
                	System.out.printf(Locale.US,"%-26s %9.2f%n", "IVA 15 %", subT*IVA);
                	System.out.printf(Locale.US,"%-26s %9.2f%n", "TOTAL", subT*(1+IVA));
                	
                }
                case 0 -> System.out.println("Gracias por su compra.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}
