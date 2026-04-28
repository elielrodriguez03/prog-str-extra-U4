# Examen Extraordinario (Individual) - Rescate JavaFX 

## Propósito
Este examen evalúa tu capacidad para seguir y corregir el flujo de una aplicación JavaFX con arquitectura de 3 capas:

Controller → Service → Repository → Archivo → UI

El proyecto abre en IntelliJ, pero contiene **5 errores intencionales** relacionados con el flujo. Debes diagnosticar y corregir **mínimo 3**.


---

## Reglas de trabajo y entrega (sin excepciones)
1) Trabajo **individual**.
2) Crea una rama desde `main` con el formato:
   - `user/<tu-usuario-github>`
3) Realiza **mínimo 3 commits** (uno por corrección). Ejemplos:
   - `fix: corrige validación de folio`
   - `fix: carga inicial desde archivo`
   - `fix: guardar todos los registros en archivo`
4) Al terminar, solicitarás que el docente te agregue como colaborador y subirás tus cambios **en tu rama**.
5) No se permite subir a `main` directamente.

---

## Aprobación y puntaje
- Hay 5 errores (E1–E5).
- Para **aprobar**: corregir **mínimo 3 errores**.
- Cada error corregido vale **2 puntos** (máximo 10).
- Si el README no incluye diagnóstico y flujo: **-2 puntos** aunque funcione.

---

## Qué debe funcionar al final
1) Alta de préstamo
- Captura: Folio, Alumno, Equipo
- Valida datos y evita duplicados por folio.
- Agrega y se refleja en la tabla.

2) Cambiar estatus
- Seleccionas un préstamo y alterna entre `PENDIENTE` y `DEVUELTO`.

3) Eliminar
- Seleccionas un préstamo y lo eliminas.

4) Persistencia en archivo
- Guarda en `data/prestamos.csv`.
- Al reiniciar, carga el archivo y se muestra en la tabla.

---

## Estructura (3 capas)
- `mx.utez.rescate.controller` → UI/eventos
- `mx.utez.rescate.service` → reglas/validaciones/flujo
- `mx.utez.rescate.repository` → lectura/escritura CSV
- `data/prestamos.csv` → archivo de persistencia

---

## Lista de errores intencionales (solo se indica el flujo)
E1 (Service - validación):
- El alta rechaza datos aunque parezcan correctos.

E2 (Controller - carga inicial):
- No se cargan préstamos del archivo al iniciar (aunque el archivo exista).

E3 (Controller/UI - refresco de tabla):
- Cambios no se reflejan inmediatamente en la tabla.

E4 (Repository - guardado):
- El archivo final NO conserva todos los registros.

E5 (Service - duplicados):
- Se permiten duplicados por folio (comparación defectuosa).

En el código verás comentarios `// PISTA:` que orientan al flujo.

---

## Qué debes escribir aquí (obligatorio)
Agrega al final del README:

### Mi diagnóstico y correcciones
1) Errores corregidos (E1, E2, ...)
2) Por cada error:
   - Síntoma
   - Dónde estaba (clase/método)
   - Qué cambiaste (breve)
3) Explica el flujo correcto:
   - Alta (6–8 pasos)
   - Eliminar o Cambiar estatus (6–8 pasos)

---

## Ejecutar en IntelliJ IDEA
### Requisitos
- IntelliJ IDEA
- JDK 21: **Eclipse Temurin 21**

### Pasos
1) File → Open… y abre la carpeta del proyecto (donde está `pom.xml`).
2) Espera a que IntelliJ importe Maven.
3) File → Project Structure… → Project SDK: **Temurin 21**
4) Abre `src/main/java/mx/utez/rescate/App.java`
5) Presiona **Run (▶)** sobre la clase `App`.

### Si aparece: "JavaFX runtime components are missing"
- Confirma que abriste el proyecto como **Maven** (debe aparecer el panel Maven).
- En Maven panel: click derecho en proyecto → **Reload Project**
- Verifica que existe `src/main/java/module-info.java` (sin paquete).
- Vuelve a ejecutar `App`.

---

## Archivo de datos
Ubicación: `data/prestamos.csv`
Formato: folio,alumno,equipo,estatus

Ejemplo:
A00001,Juan Perez,Laptop,PENDIENTE

---

## Sección del alumno (llenar al final)
Nombre:
Usuario GitHub:
Rama:
Errores corregidos:

### Mi diagnóstico y correcciones
Errores corregidos (E1, E5)

1. Síntoma: error en el PrestamoService en el "if que evalua el folio" tenia un (;) punto y coma".

1. Dónde estaba (clase/método)
1.-En la clase PrestamoService, metodo; add.

1. Qué cambiaste (breve)
1.- borre el ";" de el If donde esta el folio tenia uno al final antes de la llave(}).

5. Síntoma: comparacion incorrrecta, los mensajes no se pueden comprarar con comparadores logicos.

5. Dónde estaba (clase/método)
clase PrestamoService y metodo add.

5. Qué cambiaste (breve)
Cambie el comparador logico de "p.getFolio() == folio" por "p.getFolio().equals(folio)"

3. Síntoma: reflejan cambios en tabla, y agregue las variables para que se almacenaran.

3. Dónde estaba (clase/método)
clase MainController, metodo refresh tabla.

3. Qué cambiaste (breve)
agregue esta linea para que se reflejara en la tabla los datos "tableItems.setAll(temp);"
agregue para que se almacene la variable = ejemplo " String folio = txtFolio.getText();"

Explica el flujo correcto:
Alta (6–8 pasos)
Eliminar o Cambiar estatus (6–8 pasos)

