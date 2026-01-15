package PUNTODEVENTA;

//Clase Clientes
public class Clientes {
 private int id;
 private String nombre;
 private int numeroMesa;
 private int precioTotal;

 public Clientes(int id, String nombre, int numeroMesa, int precioTotal) {
     this.id = id;
     this.nombre = nombre;
     this.numeroMesa = numeroMesa;
     this.precioTotal = precioTotal;
 }

 // Getters y Setters
 public int getId() { return id; }
 public void setId(int id) { this.id = id; }
 
 public String getNombre() { return nombre; }
 public void setNombre(String nombre) { this.nombre = nombre; }
 
 public int getNumeroMesa() { return numeroMesa; }
 public void setNumeroMesa(int numeroMesa) { this.numeroMesa = numeroMesa; }
 
 public int getPrecioTotal() { return precioTotal; }
 public void setPrecioTotal(int precioTotal) { this.precioTotal = precioTotal; }
}

