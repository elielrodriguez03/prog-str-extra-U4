package mx.utez.rescate.model;

import java.util.Objects;

public class Prestamo {
    private String folio;
    private String alumno;
    private String equipo;
    private EstatusPrestamo estatus;

    public Prestamo(String folio, String alumno, String equipo, EstatusPrestamo estatus) {
        this.folio = folio;
        this.alumno = alumno;
        this.equipo = equipo;
        this.estatus = estatus;
    }

    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }

    public String getAlumno() { return alumno; }
    public void setAlumno(String alumno) { this.alumno = alumno; }

    public String getEquipo() { return equipo; }
    public void setEquipo(String equipo) { this.equipo = equipo; }

    public EstatusPrestamo getEstatus() { return estatus; }
    public void setEstatus(EstatusPrestamo estatus) { this.estatus = estatus; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prestamo prestamo)) return false;
        return Objects.equals(folio, prestamo.folio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(folio);
    }
}
