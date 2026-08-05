package com.example.SistemaCaja.controllers;

import com.example.SistemaCaja.models.MovimientoCaja;
import com.example.SistemaCaja.services.IMovimientoCajaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos-caja")
@RequiredArgsConstructor
public class MovimientoCajaRestController {

    private final IMovimientoCajaService movimientoCajaService;

    @GetMapping
    public List<MovimientoCaja> listar(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) Long cuentaCajaId) {
        return movimientoCajaService.obtenerTodos(fechaInicio, fechaFin, tipo, cuentaCajaId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovimientoCaja> obtenerPorId(@PathVariable Long id) {
        MovimientoCaja movimientoCaja = movimientoCajaService.obtenerPorId(id);
        return movimientoCaja == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(movimientoCaja);
    }

    @PostMapping
    public ResponseEntity<MovimientoCaja> crear(@Valid @RequestBody MovimientoCaja movimientoCaja) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoCajaService.guardar(movimientoCaja));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovimientoCaja> actualizar(@PathVariable Long id, @Valid @RequestBody MovimientoCaja movimientoCaja) {
        if (movimientoCajaService.obtenerPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        movimientoCaja.setId(id);
        return ResponseEntity.ok(movimientoCajaService.guardar(movimientoCaja));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (movimientoCajaService.obtenerPorId(id) == null) {
            return ResponseEntity.notFound().build();
        }
        movimientoCajaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
