package ec.edu.epn.poo.lab4;
 
public class Producto {
    String nombre;     // atributos: el estado de cada objeto
    double precio;
    int stock;
    //clic aqui
    //Source > Generate Constructor using Fields
    
    //Para generar esto usar las instrucciones de arriba
	public Producto(String nombre, double precio, int stock) {
		//super();     Semana 6
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}
    
    /*
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    */

}


