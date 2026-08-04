package com.example.SistemaCaja.controllers;

import com.example.SistemaCaja.models.Empresa;
import com.example.SistemaCaja.services.IEmpresaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequiredArgsConstructor
@RequestMapping("/empresas")
public class EmpresaController {

    private final IEmpresaService empresaService;

    // 1. Obtener todas las empresas: GET /api/empresas
    @GetMapping
    public String listarEmpresas(Model model){
        model.addAttribute("empresas",empresaService.obtenerTodas());
        return "empresas/lista";
    }

    // 2. Formulario para CREAR (Envía objeto nuevo vacío)
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model){
        model.addAttribute("empresa",new Empresa());
        model.addAttribute("titulo","Registrar Nueva Empresa");
        return "empresas/formulario";
    }

    // 3. Formulario para EDITAR (Envía objeto cargado de la BD)
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model){
        Empresa empresa = empresaService.obtenerPorId(id);
        if(empresa == null){
            return "redirect:/empresas";
        }
        model.addAttribute("empresa", empresa);
        model.addAttribute("titulo", "Editar Empresa");
        return "empresas/formulario";// <--- Reutiliza la misma plantilla formulario.html
    }

    // 4. Guardar (Guarda tanto nuevos como editados)
    @PostMapping("/guardar")
    public String guardarEmpresa(@Valid @ModelAttribute("empresa") Empresa empresa, BindingResult result, Model model){
        if(result.hasErrors()){
            // Si hay error de validación, reestablecemos el título según si es edición o registro nuevo
            model.addAttribute("titulo",(empresa.getId() == null) ? "Registrar Nueva Empresa" : "Editar Empresa");
            return "empresas/formulario";
        }
        empresaService.guardar(empresa);// JPA detecta si es INSERT o UPDATE según el ID
        return "redirect:/empresas";
    }

    // 5. Eliminar
    @GetMapping("/eliminar/{id}")
    public String eliminarEmpresa(@PathVariable Long id){
        empresaService.eliminar(id);
        return "redirect:/empresas";
    }

}
