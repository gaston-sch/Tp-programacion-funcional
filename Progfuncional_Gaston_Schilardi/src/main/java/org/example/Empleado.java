package org.example;

import lombok.*;

@Getter
@AllArgsConstructor
public class Empleado {

    public String nombre;
    public String departamento;
    public int edad;
    public long salario;
@Override
    public String toString(){
    return "El empleado: "+ nombre+ " del departamento "+departamento;
}
}
