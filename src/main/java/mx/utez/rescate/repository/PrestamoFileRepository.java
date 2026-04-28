package mx.utez.rescate.repository;

import mx.utez.rescate.model.EstatusPrestamo;
import mx.utez.rescate.model.Prestamo;
import mx.utez.rescate.util.PathsConfig;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PrestamoFileRepository {

    private final Path path = PathsConfig.dataFile();

    public List<Prestamo> load() {
        List<Prestamo> result = new ArrayList<Prestamo>();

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
                }
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private String toLine(Prestamo p) {
        return p.getFolio() + "," + p.getAlumno() + "," + p.getEquipo() + "," + p.getEstatus().name();
    }
}
/*
package com.tienda.inventariojavafx.repository;

import com.tienda.inventariojavafx.model.Producto;
import javafx.collections.ObservableList;
import java.io.*;
        import java.util.ArrayList;
import java.util.List;

public class ProductoRepository {

    private final String ARCHIVO = "productos.txt";

    public List<Producto> cargarProductos() {
        List<Producto> lista = new ArrayList<>();
        File file = new File(ARCHIVO);

        if (!file.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length == 5) {
                    Producto p = new Producto(
                            datos[0],
                            datos[1],
                            Double.parseDouble(datos[2]),
                            Integer.parseInt(datos[3]),
                            datos[4]
                    );
                    lista.add(p);
                }
            }
        } catch (Exception e) {
            System.out.println("Hubo un error al cargar los productos: " + e.getMessage());
        }
        return lista;
    }

    public void guardarProductos(ObservableList<Producto> productos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Producto p : productos) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Hubo un error al guardar los productos: " + e.getMessage());
        }
    }
}
*/
