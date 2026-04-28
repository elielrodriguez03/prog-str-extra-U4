package mx.utez.rescate.service;

import mx.utez.rescate.model.EstatusPrestamo;
import mx.utez.rescate.model.Prestamo;
import mx.utez.rescate.repository.PrestamoFileRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PrestamoService {

    private final PrestamoFileRepository repository = new PrestamoFileRepository();
    private final List<Prestamo> prestamos = new ArrayList<>();

    public List<Prestamo> getAll() {
        return prestamos;
    }

    public void loadFromFile() {
        prestamos.clear();
        prestamos.addAll(repository.load());
    }

    public String add(String folio, String alumno, String equipo) {
        // ERROR INTENCIONAL (E1): validación defectuosa.
        // PISTA: si siempre falla "Folio inválido", revisa la condición.
        if (folio == null || folio.trim().isEmpty()) { // quite ;
            return "Folio inválido";
        }

        if (alumno == null || alumno.trim().length() < 3){
            return "Alumno inválido";
        }
        if (equipo == null || equipo.trim().length() < 3){
            return "Equipo inválido";
        }

        // ERROR INTENCIONAL (E5): duplicados se permiten (comparación incorrecta).
        // PISTA: comparar Strings con == puede fallar.
        for (Prestamo p : prestamos) {
            if (Objects.equals(p.getFolio(), folio)) { // cambie if (p.getFolio() == folio) {

                return "Folio duplicado";
            }
        }

        prestamos.add(new Prestamo(folio.trim(), alumno.trim(), equipo.trim(), EstatusPrestamo.PENDIENTE));
        repository.save(prestamos);
        return null;
    }

    public String toggleStatus(String folio) {
        if (folio == null) return "Selecciona un registro";
        for (Prestamo p : prestamos) {
            if (p.getFolio().equals(folio)) {
                p.setEstates(p.getEstatus() == EstatusPrestamo.PENDIENTE ? EstatusPrestamo.DEVUELTO : EstatusPrestamo.PENDIENTE);
                repository.save(prestamos);
                return null;
            }
        }
        return "No encontrado";
    }

    public String delete(String folio) {
        if (folio == null) return "Selecciona un registro";
        boolean removed = prestamos.removeIf(p -> p.getFolio().equals(folio));
        if (!removed) return "No encontrado";
        repository.save(prestamos);
        return null;
    }
}
