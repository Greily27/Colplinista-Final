package com.sena.colplinista.controller;

import com.sena.colplinista.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // ¡Importante! Necesario para pasar datos a la vista
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class HomeUserController {

    // 1. Declarar el servicio
    private final DashboardService dashboardService;

    // 2. Inyectar el servicio a través del constructor
    public HomeUserController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // 3. Modificar el método index() para cargar los datos
    @GetMapping({"/", "/index", "/home"})
    public String index(Model model) { // Asegúrate de recibir el objeto Model
        
        // Obtener los datos del DashboardService
        Map<String, Long> estadisticas = dashboardService.getEstadisticas();
        
        // Pasar las estadísticas al modelo. Estas son las variables de Thymeleaf:
        model.addAttribute("estudiantes", estadisticas.get("totalEstudiantes"));
        model.addAttribute("docentes", estadisticas.get("totalDocentes"));
        model.addAttribute("cursos", estadisticas.get("totalCursos"));

        // Retorna el nombre del archivo de plantilla (index.html)
        return "index"; 
    }

    @GetMapping("/nosotros")
    public String nosotros() {
        return "usuario/nosotros"; 
    }

    @GetMapping("/artes")
    public String artes() {
        return "usuario/artes"; 
    }

    @GetMapping("/blog")
    public String blog() {
        return "usuario/blog";
    }

    @GetMapping("/contacto")
    public String contacto() {
        return "usuario/contacto"; 
    }
}