package org.example;

import lombok.*;


@Data
@AllArgsConstructor

public class Producto {
    public String Nombre;
    public String Categoria;
   public int precio;
    public int Stock;


  /*  public int getprecio() {
        return (int) precio;
    }*/
}
