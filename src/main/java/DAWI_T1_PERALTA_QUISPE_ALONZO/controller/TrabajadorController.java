package DAWI_T1_PERALTA_QUISPE_ALONZO.controller;
import DAWI_T1_PERALTA_QUISPE_ALONZO.model.Trabajador;
import DAWI_T1_PERALTA_QUISPE_ALONZO.service.TrabajadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/trabajadores")
public class TrabajadorController {
    @Autowired
    private TrabajadorService service;
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("trabajadores",
                service.listar());
        return "listadoApellido";
    }
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("trabajador",
                new Trabajador());
        return "registroApellido";
    }
    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute Trabajador trabajador) {
        service.guardar(trabajador);
        return "redirect:/trabajadores";
    }
    @GetMapping("/editar/{id}")
    public String editar(
            @PathVariable Integer id,
            Model model) {
        model.addAttribute(
                "trabajador",
                service.buscarPorId(id));
        return "registroApellido";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(
            @PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/trabajadores";
    }
}