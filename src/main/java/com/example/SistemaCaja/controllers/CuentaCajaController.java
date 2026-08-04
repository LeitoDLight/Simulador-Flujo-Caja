package com.example.SistemaCaja.controllers;

import com.example.SistemaCaja.models.CuentaCaja;
import com.example.SistemaCaja.services.ICuentaCajaService;
import com.example.SistemaCaja.services.IEmpresaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cuentas")
@RequiredArgsConstructor
public class CuentaCajaController {

    private final ICuentaCajaService cuentaCajaService;
    private final IEmpresaService empresaService;

    // 1. Listar todas las cuentas
    @GetMapping
    public String listarCuentas(Model model) {
        model.addAttribute("cuentas", cuentaCajaService.obtenerTodas());
        return "cuentas/lista";
    }

    // 2. Mostrar formulario de nueva cuenta
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevaCuenta(Model model) {
        model.addAttribute("cuentaCaja", new CuentaCaja());
        model.addAttribute("empresas", empresaService.obtenerTodas()); // Para el desplegable
        return "cuentas/formulario";
    }

    // 3. Guardar o actualizar cuenta
    @PostMapping("/guardar")
    public String guardarCuenta(@ModelAttribute("cuentaCaja") CuentaCaja cuenta) {
        cuentaCajaService.guardar(cuenta);
        return "redirect:/cuentas";
    }

    // 4. Editar cuenta existente
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("cuentaCaja", cuentaCajaService.obtenerPorId(id));
        model.addAttribute("empresas", empresaService.obtenerTodas());
        return "cuentas/formulario";
    }

    // 5. Eliminar cuenta
    @GetMapping("/eliminar/{id}")
    public String eliminarCuenta(@PathVariable Long id) {
        cuentaCajaService.eliminar(id);
        return "redirect:/cuentas";
    }
}