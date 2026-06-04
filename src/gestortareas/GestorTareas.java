package gestortareas;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Scanner;

public class GestorTareas {
     private static String ruta = "GestorDeTareas.txt";
     private static int tareas = 0;
    public static void main(String[] args) {
        boolean salir = false;
        Scanner sc = new Scanner(System.in).useDelimiter("\n");
        
        
        do{
        System.out.println("GESTOR DE TAREAS\n=============");
        System.out.println("1) Agregar Tarea");
        System.out.println("2) Mostrar Tarea");
        System.out.println("3) Completar Tarea");
        System.out.println("4) Salir");
            System.out.print("Selecione una opcion: ");
        char op = sc.next().toLowerCase().charAt(0);
        switch(op){
            
            case '1':
                System.out.print("Ingresar la nueva tarea: ");
                String agregarTarea = sc.next();
                Escribir(agregarTarea);
                break;
            case '2':
                leerArchivo();
                break;
            case '3':
                System.out.println("Numero de tarea a completar: ");
                int tarea = sc.nextInt();
                completarTarea(tarea);
                break;
            case '4':
                System.out.println("Saliendo...");
                salir=true;
                break;
            default:
                System.out.println("Opcion invalida");
                break;
        }
        
        }while(!salir);
    }
    public static void Escribir(String tarea){
        try {
            FileWriter gestorTarea = new FileWriter(ruta, true);
            tareas++;
            gestorTarea.write(tareas+". [ ] "+tarea+"\n");
            gestorTarea.close();
            System.out.println("✓ Tarea agregada: "+ tarea);
        } catch (IOException e) {
            System.out.println("Error al crear el archivo");
            e.printStackTrace();
        }
    }
    public static void leerArchivo() {
        try (FileReader fr = new FileReader(ruta)) {
            int caracter;
            System.out.println("===== Tareas ======");
            while ((caracter = fr.read()) != -1) {
                System.out.print((char) caracter);
            }
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
    
    public static void completarTarea(int numeroLinea) {
        StringBuilder archivoCompleto = new StringBuilder();
        StringBuilder lineaActual = new StringBuilder();
        int numLinea = 1;
        boolean modificado = false;
        try (FileReader fr = new FileReader(ruta)) {
            int caracter;           
            while ((caracter = fr.read()) != -1) {
                char c = (char) caracter;
                lineaActual.append(c);
                if (c == '\n') {
                    String linea = lineaActual.toString();
                    if (numLinea == numeroLinea && linea.contains("[ ]")) {
                        linea = linea.replace("[ ]", "[✓]");
                        modificado = true;
                        System.out.println("✓ Tarea " + numeroLinea + " marcada como completada");
                    }
                    
                    archivoCompleto.append(linea);
                    lineaActual = new StringBuilder();
                    numLinea++;
                }
            }
            
            if (lineaActual.length() > 0) {
                String linea = lineaActual.toString();
                if (numLinea == numeroLinea && linea.contains("[ ]")) {
                    linea = linea.replace("[ ]", "[✓]");
                    modificado = true;
                    System.out.println("✓ Tarea #" + numeroLinea + " completada");
                }
                archivoCompleto.append(linea);
            }
            
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
            return;
        }
        
        if (modificado) {
            try (FileWriter fw = new FileWriter(ruta)) {
                fw.write(archivoCompleto.toString());
                System.out.println("Archivo guardado exitosamente");
            } catch (IOException e) {
                System.err.println("Error al guardar: " + e.getMessage());
            }
        } else {
            System.out.println("No se encontro la tarea " + numeroLinea + " o ya estaba marcada");
        }
    }
    
            
    
}
