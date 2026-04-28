package mx.utez.rescate.repository;

import mx.utez.rescate.model.EstatusPrestamo;
import mx.utez.rescate.model.Prestamo;
import mx.utez.rescate.util.PathsConfig;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PrestamoFileRepository {

    private final Path path = PathsConfig.dataFile();

    public List<Prestamo> load() {
        List<Prestamo> result = new ArrayList<>();

        if (!Files.exists(path)) {
            return result;
        }

        try (var br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length < 4) continue;

                String folio = parts[0].trim();
                String alumno = parts[1].trim();
                String equipo = parts[2].trim();
                String estatusStr = parts[3].trim();

                EstatusPrestamo estatus = EstatusPrestamo.valueOf(estatusStr);
                result.add(new Prestamo(folio, alumno, equipo, estatus));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public boolean save(List<Prestamo> prestamos) {
        try {
            Files.createDirectories(path.getParent());

            // ERROR INTENCIONAL (E4): NO conserva todos los registros.
            // PISTA: revisa si el archivo final tiene 1 o todos los préstamos.
            for (Prestamo p : prestamos) {
                try (var bw = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                    bw.write(toLine(p));
                    bw.newLine();
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
                }

            } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return true;

    }

    private String toLine(Prestamo p) {
        return p.getFolio() + "," + p.getAlumno() + "," + p.getEquipo() + "," + p.getEstatus().name();
    }
}
