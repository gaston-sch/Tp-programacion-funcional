package org.example;

import lombok.*;
@Getter
@AllArgsConstructor
public class Libro {

    public String titulo;
    public String autor;
    public int paginas;
    public long precio;

    @Override
    public String toString(){
        return "Libro: "+titulo+" de "+autor;
    }
}
