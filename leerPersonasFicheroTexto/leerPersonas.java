/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3.leerPersonasFicheroTexto;

import java.util.Scanner;
import java.io.*;

/**
 *
 * @author sergiogutierrez
 */
public class leerPersonas {
    private static Scanner sc = new Scanner(System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int opcion;
        //Menu principal con los metodos
        do{
            mostrarMenuPrincipal();
            opcion = pedirEntero("Elige una opcion");
            
            switch (opcion) {
                case 1:
                    escribirPersonas();
                    break;
                case 2:
                    leerPersonas();
                    break;
                case 0:
                    System.out.println("Gracias por utilizar el programa");
                    break;
                default:
                    System.out.println("Indica una opcion valida");
                 
            }
        }while (opcion != 0);
    }
    
    
    //Opciones menu y submenu
    private static void mostrarMenuPrincipal(){
        
        System.out.println("***MENÚ PRINCIPAL***");
        System.out.println("1. Escribir persona al fichero");
        System.out.println("2. Leer personas del fichero");
        System.out.println("0. Salir");
        
    }
    
    private static void mostrarSubmenuLectura(){
        
        System.out.println("***SUBMENÚ LECTURA***");
        System.out.println("1. Leer todo el archivo");
        System.out.println("2. Leer persona por nombre");
    }
    
    
    //metodo escribir persona
    private static void escribirPersonas(){
        
        System.out.println("Introduce la ruta completa del fichero");
        String rutaFichero = sc.nextLine();
        
        try(BufferedWriter bw = new BufferedWriter (new FileWriter(rutaFichero, true))){
            
            System.out.println("Introduce el nombre: ");
            String nombre = sc.nextLine().trim();
            
            System.out.println("Introduce el apellido: ");
            String apellido = sc.nextLine().trim();
            
            System.out.println("Introduce la ciudad: ");
            String ciudad = sc.nextLine().trim();
            
            System.out.println("Introduce la nacionalidad: ");
            String nacionalidad = sc.nextLine().trim();
            
            System.out.println("Introduce la edad: ");
            int edad = Integer.parseInt(sc.nextLine().trim());
            
            persona persona = new persona(nombre, apellido, ciudad, nacionalidad, edad);
            bw.write(persona.toFileString());
            bw.newLine();
            
            System.out.println("Persona añadida correctamente");
            
        }catch (IOException e){
            System.out.println("Error al escribir en el fichero: " + e.getMessage());
        }
    }
    
        // metodo para verificar fichero de lectura
    private static void leerPersonas(){
        System.out.println("Indica la ruta completa del fichero");
        String ruta = sc.nextLine();
        
        File archivo = new File(ruta);
        if(!archivo.exists()){
            System.out.println("El fichero no existe");
            return;
        }
        
        mostrarSubmenuLectura();
        int opcion = pedirEntero("Indica una opcion");
        
        switch (opcion){
            case 1:
                leerTodo(archivo);
                break;
            case 2:
                leerPersonaPorNombre(archivo);
                break;
            default:
                System.out.println("Opcion no valida");
                
           
        }
        
    }
    // metodo lectura de todo el fichero
    private static void leerTodo(File archivo){
        try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            System.out.println("Lista de personas");
            while((linea = br.readLine()) != null){
                persona p = persona.fromFileString(linea);
                if(p != null){
                    System.out.println(p.mostrar());
                }
            }
        }catch (IOException e){
            System.out.println("Error al leer el fichero: " + e.getMessage());
        
         }
    }
    //metodo lectura filtrando por persona
    private static void leerPersonaPorNombre(File archivo){
        System.out.println("Introduce el nombre a buscar");
        String nombreBuscado = sc.nextLine();
        
        try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            boolean encontrado = false;
            while ((linea = br.readLine()) !=null){
                persona p = persona.fromFileString(linea);
                if(p != null && p.getNombre().equalsIgnoreCase(nombreBuscado)){
                    System.out.println(p.mostrar());
                    encontrado = true;
                }
            }
            if (!encontrado){
                System.out.println("No se encontro ninguna persona con ese nombre");
            }
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }
    
    // metodo pedir entero
    private static int pedirEntero(String mensaje){
        while(true){
        System.out.println(mensaje);
        String input = sc.nextLine().trim();
        try{
            return Integer.parseInt(input);
        }catch (NumberFormatException e){
            System.out.println("Dbes introducir un numero valido");
            
        }
    }
    }
}
    
    
    
