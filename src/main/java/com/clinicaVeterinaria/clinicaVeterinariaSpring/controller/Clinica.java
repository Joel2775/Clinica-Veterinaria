package com.clinicaVeterinaria.clinicaVeterinariaSpring.controller;

import com.clinicaVeterinaria.clinicaVeterinariaSpring.model.Mascota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/clinica")
public class Clinica {
    private List<Mascota> mascotas = new ArrayList<>();

    public Clinica() {
        mascotas.add(new Mascota(1L, "Firulais", "Perro", LocalDate.of(2012,6,20), "Juan Perez"));
        mascotas.add(new Mascota(2L, "Michi", "Gato", LocalDate.of(2020,12,14), "Ana Gomez"));
        mascotas.add(new Mascota(3L, "Nemo", "Pez", LocalDate.of(2024,3,2), "Carlos Lopez"));
    }

    @GetMapping("/mascotas")
    public ResponseEntity<List<Mascota>> obtenerMascotas() {
        return ResponseEntity.status(HttpStatus.OK).body(mascotas);
    }

    @GetMapping("/mascotas/{id}")
    public ResponseEntity<Mascota> obtenerMascotaPorId(@PathVariable Long id) {
        for (Mascota mascota : mascotas) {
            if (mascota.getId().equals(id)) {
                return ResponseEntity.status(HttpStatus.OK).body(mascota);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/mascotas/menores")
    public ResponseEntity<List<Mascota>> obtenerMascotasMenoresDeDosAnios(@RequestParam int edad) {
        List<Mascota> resultados = new ArrayList<>();
        LocalDate fechaLimite = LocalDate.now().minusYears(edad);
        for (Mascota mascota : mascotas) {
            if (mascota.getFechaNacimiento().isAfter(fechaLimite)) {
                resultados.add(mascota);
            }
        }
        return ResponseEntity.status(HttpStatus.OK).body(resultados);
    }

    @PostMapping("/mascotas/crearMascota")
    public ResponseEntity<Mascota> crearMascota(@RequestBody Mascota nuevaMascota) {
        mascotas.add(nuevaMascota);
        System.out.println("Nueva mascota agregada: ");
        System.out.println("ID: " + nuevaMascota.getId());
        System.out.println("Nombre: " + nuevaMascota.getNombre());
        System.out.println("Especie: " + nuevaMascota.getEspecie());
        System.out.println("Fecha de Nacimiento: " + nuevaMascota.getFechaNacimiento());
        System.out.println("Propietario: " + nuevaMascota.getPropietario());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Content-Type", "application/json")
                .header("Cache-Control", "no-cache")
                .header("X-App-Version", "1.0")
                .header("X-Response-Time", LocalDateTime.now().toString())
                .body(nuevaMascota);
    }
}

