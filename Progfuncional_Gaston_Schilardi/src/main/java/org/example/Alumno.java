package org.example;

import lombok.*;

@Getter
@AllArgsConstructor
public class Alumno {
    public String nombre;

    public String curso;
    public int nota;


    @Override
    public String toString() {
        return nombre + "  nota: " + nota + "  del curso  " + curso;
    }
}
