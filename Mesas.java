package PUNTODEVENTA;

//Clase Mesas
public class Mesas {
private int id;
private String numero;
private String cliente;
private double precio;

public Mesas(int id, String numero) {
   this.id = id;
   this.numero = numero;
   this.cliente = "Vacante";
   this.precio = 0.0;
}

// Getters y Setters
public int getId() { return id; }
public void setId(int id) { this.id = id; }

public String getNumero() { return numero; }
public void setNumero(String numero) { this.numero = numero; }

public String getCliente() { return cliente; }
public void setCliente(String cliente) { this.cliente = cliente; }

public double getPrecio() { return precio; }
public void setPrecio(double precio) { this.precio = precio; }
}

