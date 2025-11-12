/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import model.Inscripcion;
import java.nio.file.Files;

/**
 *
 * @author maria
 */
public class SesionService {

    private final List<Inscripcion> inscripciones = new ArrayList<>();

    private static Path ARCHIVO = Path.of("C:\\Users\\maria\\OneDrive\\Documentos\\NetBeansProjects\\Check_in_aula\\inscripciones.txt"); //creamos la ruta del archivo 

    public void registrar(String nombre, String documento, String curso) throws IOException {
        if (nombre == null || nombre.isBlank()) {
            nombre = "(sin nombre)";
        }
        if (documento == null) {
            documento = "";
        }
        if (curso == null || curso.isBlank()) {
            curso = "Prog 1";
        }
        Inscripcion unaInscripcion = new Inscripcion(nombre.trim(), documento.trim(), curso.trim(), LocalDateTime.now());//crea un objeto

        inscripciones.add(unaInscripcion); //Agrega el objeto al array
        
        guardarTxt();//llamo a la función guardarTxt para guardar en el archivo
    }

    public void guardarTxt() throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Inscripcion unaInscripcion : inscripciones) {
            lineas.add(unaInscripcion.getNombre() + " | " + unaInscripcion.getDocumento() + " | " + unaInscripcion.getCurso() + " | " + unaInscripcion.getFechaHora());
        }
        Files.write(ARCHIVO, lineas);
    }

    public void cargarTxt() throws IOException {
        inscripciones.clear();
        if (!Files.exists(ARCHIVO) || Files.size(ARCHIVO) == 0) {
            return;
        }
        //Si el achivo existe lo cargamos en el array.
        List<String> lineas = new ArrayList<>();
        lineas = Files.readAllLines(ARCHIVO); // para escribir es write, para leer todas las lineas es readAlllines

        for (String unaLinea : lineas) { // Recorremos cada linea del archivo txt cargado en el array lineas.
            if (!unaLinea.isBlank()) { //comp´robamos que la liena no esté en blanco
                String[] partes = unaLinea.split("\\s*\\|\\s*"); // \\s* ignora los espacion en blancos. Podriamos sacarlos cuando agregamos la linea, pero no queda prolijamente visible.
                // si en el txt se guarda así: Ana Pérez | 51234567 | Prog 2 | 2025-11-06T09:30:00 -> el resultado es así: partes = ["Ana Pérez", "51234567", "Prog 2", "2025-11-06T09:30:00"]
                String nombre = partes[0];
                String documento = partes[1];
                String curso = partes[2];
                LocalDateTime fechaHora = LocalDateTime.parse(partes[3]);
                Inscripcion unaInscripcion = new Inscripcion(nombre, documento ,curso, fechaHora); // creamos el objeto
                inscripciones.add(unaInscripcion); // Y lo agregamos al array

            }

        }

    }

    public List<Inscripcion> listar() throws IOException {
        cargarTxt();
        return Collections.unmodifiableList(inscripciones);
    }

    public List<Inscripcion> buscar(String q) throws IOException {
        if (q == null || q.isBlank()) {
            return listar();
        }
        String s = q.toLowerCase();
        return inscripciones.stream()
                .filter(i -> i.getNombre().toLowerCase().contains(s) || i.getDocumento().toLowerCase().contains(s))
                .collect(Collectors.toList());
    }

    public String resumen() {
        Map<String, Long> porCurso = inscripciones.stream()
                .collect(Collectors.groupingBy(Inscripcion::getCurso, LinkedHashMap::new, Collectors.counting()));
        StringBuilder sb = new StringBuilder();
        sb.append("Total: ").append(inscripciones.size()).append("\nPor curso:\n");
        for (var e : porCurso.entrySet()) {
            sb.append(" - ").append(e.getKey()).append(": ").append(e.getValue()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Datos de prueba para arrancar la app.
     */
   /* public void cargarDatosDemo() {
        registrar("Ana Pérez", "51234567", "Prog 2");
        registrar("Luis Gómez", "49887766", "Prog 1");
        registrar("Camila Díaz", "53422110", "Base de Datos");
    }*/

}
