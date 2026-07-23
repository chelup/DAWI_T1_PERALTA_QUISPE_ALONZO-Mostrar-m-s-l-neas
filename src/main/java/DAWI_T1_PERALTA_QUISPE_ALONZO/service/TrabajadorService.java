package DAWI_T1_PERALTA_QUISPE_ALONZO.service;

import DAWI_T1_PERALTA_QUISPE_ALONZO.model.Trabajador;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrabajadorService {

    private List<Trabajador> trabajadores = new ArrayList<>();
    private Integer contador = 1;

    public TrabajadorService() {

        trabajadores.add(
                new Trabajador(contador++,
                        "Juan",
                        "Perez",
                        "Analista",
                        2500.0,
                        "Activo"));

        trabajadores.add(
                new Trabajador(contador++,
                        "Maria",
                        "Lopez",
                        "Programador",
                        3000.0,
                        "Activo"));

        trabajadores.add(
                new Trabajador(contador++,
                        "Carlos",
                        "Torres",
                        "Diseñador",
                        2800.0,
                        "Activo"));

        trabajadores.add(
                new Trabajador(contador++,
                        "Ana",
                        "Ruiz",
                        "Soporte",
                        2200.0,
                        "Inactivo"));

        trabajadores.add(
                new Trabajador(contador++,
                        "Luis",
                        "Flores",
                        "Administrador",
                        3500.0,
                        "Activo"));
    }

    public List<Trabajador> listar() {
        return trabajadores;
    }

    public void guardar(Trabajador trabajador) {

        if (trabajador.getId() == null) {

            trabajador.setId(contador++);
            trabajadores.add(trabajador);

        } else {

            for (int i = 0; i < trabajadores.size(); i++) {

                if (trabajadores.get(i).getId()
                        .equals(trabajador.getId())) {

                    trabajadores.set(i, trabajador);
                    break;
                }
            }
        }
    }

    public Trabajador buscarPorId(Integer id) {

        for (Trabajador t : trabajadores) {

            if (t.getId().equals(id)) {
                return t;
            }
        }

        return null;
    }

    public void eliminar(Integer id) {

        trabajadores.removeIf(
                t -> t.getId().equals(id)
        );
    }
}