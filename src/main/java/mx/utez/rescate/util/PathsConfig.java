package mx.utez.rescate.util;

import java.nio.file.Path;

public class PathsConfig {
    private PathsConfig() {}

    public static Path dataFile() {
        return Path.of("data", "prestamos.csv");
    }
}
