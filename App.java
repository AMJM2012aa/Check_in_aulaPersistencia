
import console.MainConsole;
import java.io.IOException;
import logic.SesionService;
import ui.CheckInGUI;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author maria
 */
public class App {
    public static void main(String[] args) throws IOException {
        boolean usarGui = true;
        for (String a : args) if ("--gui".equalsIgnoreCase(a)) usarGui = true;

        SesionService service = new SesionService();
      //  service.cargarDatosDemo(); // datos de prueba

        if (usarGui) {
            // TODO (AHORA): crear edu.cerp.checkin.ui.CheckInGUI con método estático show(service)
            // y descomentar la línea siguiente para lanzar tu GUI.
            // edu.cerp.checkin.ui.CheckInGUI.show(service);
            CheckInGUI ventana = new CheckInGUI(); //crear una instancia del jframe para mostrarlo
            ventana.setVisible(usarGui); //mostramos el jframe en pantalla
           // System.out.println("⚠ GUI no implementada. Corre sin --gui para usar consola.");
        } else {
           // MainConsole.run(service);
        }
    }
}
