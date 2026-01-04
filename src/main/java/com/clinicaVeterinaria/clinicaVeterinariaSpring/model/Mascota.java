package com.clinicaVeterinaria.clinicaVeterinariaSpring.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
@AllArgsConstructor
public class Mascota {
    private Long id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String propietario;
}