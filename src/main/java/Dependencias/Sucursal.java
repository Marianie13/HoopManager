package Dependencias;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Agrupa varias oficinas dentro de una misma ciudad o estado.
 */
public class Sucursal {

    private final String nombre;
    private final Oficina oficinaPrincipal;
    private final List<Oficina> oficinasAdicionales;

    public Sucursal(String nombre, Oficina oficinaPrincipal) {
        this.nombre = nombre;
        this.oficinaPrincipal = oficinaPrincipal;
        this.oficinasAdicionales = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public Oficina getOficinaPrincipal() {
        return oficinaPrincipal;
    }

    public void agregarOficina(Oficina oficina) {
        if (oficina != null) {
            oficinasAdicionales.add(oficina);
        }
    }

    public List<Oficina> getOficinas() {
        List<Oficina> todas = new ArrayList<>();
        todas.add(oficinaPrincipal);
        todas.addAll(oficinasAdicionales);
        return Collections.unmodifiableList(todas);
    }
}

