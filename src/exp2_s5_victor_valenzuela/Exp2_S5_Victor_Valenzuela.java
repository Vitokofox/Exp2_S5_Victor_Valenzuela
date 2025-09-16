/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exp2_s5_victor_valenzuela;

import java.util.Scanner;

/**
 *
 * @author Victor Valenzuela
 */
public class Exp2_S5_Victor_Valenzuela {
    
  
    // Variables estaticas (Glovales)
   
    static String nombreTeatro = "Teatro Moro";
    static final int zona = 3;       // Filas: A=VIP, B=Platea, C=General
    static final int asiento = 10;   // Cantidad de asientos por fila (1..10)
    static int capacidad = zona * asiento;

    // Precios por zona
    static double valorVip = 25000.0, valorPlatea = 15000.0, valorGeneral = 10000.0;

    // Estadisticas globales
    static int totalVendidas = 0;
    static double totalIngresos = 0.0;

    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);

       
        // mapa de acientos 
        
        String[][] asientos = new String[zona][asiento];  // etiquetas A1..C10
        boolean[][] ocupado = new boolean[zona][asiento]; // ocupación por asiento

        // Construcción de etiquetas (A1..A10, B1..B10, C1..C10)
        for (int i = 0; i < zona; i++) {
            for (int x = 0; x < asiento; x++) {
                char fila = (char) ('A' + i);
                asientos[i][x] = fila + String.valueOf(x + 1);
                ocupado[i][x] = false;
            }
        }

        // almacenamirnto de entradas vendidas
        final int MAX_VENTAS = capacidad;
        int[] ids = new int[MAX_VENTAS];
        String[] ubicaciones = new String[MAX_VENTAS];          // A1, B3, etc.
        String[] tiposCliente = new String[MAX_VENTAS];          // tipo de cliente, normal, estudiante y tercera edad
        double[] preciosFinales = new double[MAX_VENTAS];         // valor de venta final
        int ventasCount = 0;
        int siguienteId = 1;

        // Menu Principal
        int opcion = 0;
        boolean salir = false;

        do {
            // Menu principal
            System.out.println("-------------------------------------------------");
            System.out.println("Bienvenido al " + nombreTeatro);
            System.out.println("-------------------------------------------------");
            System.out.println("""
                               1.- Compra de Entrada
                               2.- Promociones
                               3.- Busqueda de Entrada
                               4.- Eliminacion de Entrada
                               5.- Salir
                               Seleccione una opcion: """);
                        String entradatxt = tc.nextLine().trim();
                        
            
            

            try {
                opcion = Integer.parseInt(entradatxt);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entre 1 y 5.\n");
                continue;
            }
            if (opcion < 1 || opcion > 5) {
                System.out.println("Opción inválida. Intente nuevamente.\n");
                continue;
            }

            switch (opcion) {
                case 1 ->  { // venta
                    if (totalVendidas >= capacidad) {
                        System.out.println("No hay asientos disponibles.\n");
                    }

                    // Mostrar mapa de asientos
                    System.out.println("<< ZONA DE ASIENTOS >>  (XX = Ocupado)\nA = Zona VIP, B = Zona Platea, C = Zona General");
                    for (int i = 0; i < zona; i++) {
                        for (int x = 0; x < asiento; x++) {
                            String etiqueta = ocupado[i][x] ? "XX " : (asientos[i][x] + " ");
                            System.out.print(etiqueta);
                        }
                        System.out.println();
                    }
                    System.out.println();

                    // Lectura y validacion del asiento
                    String asientoElegido;
                    int f = -1, c = -1;
                    while (true) {
                        System.out.print("Ingrese asiento (ej: B3) o ENTER para cancelar: ");
                        asientoElegido = tc.nextLine().trim().toUpperCase();

                        if (asientoElegido.isEmpty()) {
                            System.out.println("Compra cancelada. Volviendo al menu.");
                            break; // vuelve al menu
                        }

                        if (asientoElegido.length() < 2) {
                            System.out.println("Formato invalido. Use letra + numero, por ejemplo A1, B4, C10.");
                            continue;
                        }

                        char filaChar = asientoElegido.charAt(0);
                        String numeroStr = asientoElegido.substring(1);

                        if (filaChar < 'A' || filaChar > 'C') {
                            System.out.println("La fila debe ser A, B o C.");
                            continue;
                        }

                        int numero;
                        try {
                            numero = Integer.parseInt(numeroStr);
                        } catch (NumberFormatException e) {
                            System.out.println("El numero de asiento debe estar entre 1 y " + asiento + ".");
                            continue;
                        }
                        if (numero < 1 || numero > asiento) {
                            System.out.println("El numero de asiento debe estar entre 1 y " + asiento + ".");
                            continue;
                        }

                        f = filaChar - 'A';
                        c = numero - 1;     

                        if (ocupado[f][c]) {
                            System.out.println("El asiento " + asientoElegido + " ya esta vendido. Elija otro.");
                            continue;
                        }
                        break;
                    }
                    if (asientoElegido.isEmpty()) break; // cancelado

                    // Edad
                    int edad = -1;
                    while (true) {
                        System.out.print("Ingrese su edad: ");
                        String edadTxt = tc.nextLine().trim();
                        try {
                            edad = Integer.parseInt(edadTxt);
                        } catch (NumberFormatException e) {
                            System.out.println("Debe ingresar un numero para la edad.");
                            continue;
                        }
                        if (edad < 0 || edad > 120) {
                            System.out.println("Edad invalida. Intente nuevamente.");
                            continue;
                        }
                        break;
                    }

                    // Consula se es Estudiante
                    boolean esEstudiante = false;
                    while (true) {
                        System.out.print("Eres estudiante (S/N): ");
                        String estTxt = tc.nextLine().trim().toUpperCase();
                        if (estTxt.equals("S")) { esEstudiante = true; break; }
                        if (estTxt.equals("N")) { esEstudiante = false; break; }
                        System.out.println("Respuesta invalida. Debe ser S o N.");
                    }

                    // Precio base segun zona (A=VIP, B=Platea, C=General)
                    double precioBase;
                    precioBase = switch (f) {
                    case 0 -> valorVip;
                    case 1 -> valorPlatea;
                    default -> valorGeneral;
                };
                    // Descuento (aplica uno: 10% estudiante, 15% tercera edad)
                    double descuento = 0.0;
                    if (esEstudiante) descuento = 0.10;
                    if (edad >= 65) descuento = 0.15; 

                    double precioFinal = precioBase * (1 - descuento);
                    String tipoCliente = esEstudiante ? "ESTUDIANTE" : (edad >= 65 ? "TERCERA_EDAD" : "NORMAL");

                    // Resumen y confirmación
                    System.out.println("=== Resumen de la transaccion ===");
                    System.out.println("Asiento: " + asientoElegido);
                    System.out.println("Zona: " + (f == 0 ? "VIP" : (f == 1 ? "Platea" : "General")));
                    System.out.println("Precio base: $" + Math.round(precioBase));
                    System.out.println("Descuento: " + (int)(descuento * 100) + "%");
                    System.out.println("Total a pagar: $" + Math.round(precioFinal));
                    System.out.print("Confirmar compra (S/N): ");
                    String conf = tc.nextLine().trim().toUpperCase();
                    if (!conf.equals("S")) {
                        System.out.println("Compra cancelada");
                    }

                    // Registrar venta
                    ocupado[f][c] = true;
                    ids[ventasCount] = siguienteId++;
                    ubicaciones[ventasCount] = asientoElegido;
                    tiposCliente[ventasCount] = tipoCliente;
                    preciosFinales[ventasCount] = precioFinal;
                    ventasCount++;

                    totalVendidas++;
                    totalIngresos += precioFinal;

                    System.out.println("Compra realizada Entrada #" + ids[ventasCount - 1] +
                                       " | " + asientoElegido + " | " + tipoCliente +
                                       " | $" + Math.round(precioFinal));
                }

                case 2 ->  { // Promociones
                    System.out.println("=== PROMOCIONES DISPONIBLES ===");
                    System.out.println("- Estudiantes: 10% de descuento.\n- Personas tercera edad: 15% de descuento.\n- Compra grupal (3 o mas entradas): consulta en boleteria.\n(Los descuentos no se acumulan; se aplica el mayor).");

                }

                case 3 ->  { // Busqueda
                    System.out.println("=== BUSQUEDA DE ENTRADAS ===");
                    System.out.println("1) Por numero (ID)\n2) Por ubicacion (A1..C10)\n3) Por tipo (NORMAL / ESTUDIANTE / TERCERA_EDAD)\nSeleccione: ");
                    String subTxt = tc.nextLine().trim();
                    int sub = -1;
                    try { sub = Integer.parseInt(subTxt); } catch (NumberFormatException e) {}

                switch (sub) {
                    case 1 -> {
                        System.out.print("Ingrese ID: ");
                        String idTxt = tc.nextLine().trim();
                        int buscId = -1;
                        try { buscId = Integer.parseInt(idTxt); } catch (NumberFormatException e) {}
                        boolean encontrado = false;
                        for (int i = 0; i < ventasCount; i++) {
                            if (ids[i] == buscId) {
                                System.out.println("Encontrada -> #" + ids[i] + " | " + ubicaciones[i] +
                                        " | " + tiposCliente[i] + " | $" + Math.round(preciosFinales[i]));
                                encontrado = true;
                                break;
                            }
                        }
                        if (!encontrado) System.out.println("No se encontro la entrada #" + buscId);
                        System.out.println();
                    }
                    case 2 ->                         {
                            System.out.print("Ingrese ubicacion (ej: B7): ");
                            String ub = tc.nextLine().trim().toUpperCase();
                            int cant = 0;
                            for (int i = 0; i < ventasCount; i++) {
                                if (ubicaciones[i].equalsIgnoreCase(ub)) {
                                    System.out.println("-> #" + ids[i] + " | " + ubicaciones[i] +
                                            " | " + tiposCliente[i] + " | $" + Math.round(preciosFinales[i]));
                                    cant++;
                                }
                            }   if (cant == 0) System.out.println("Sin resultados para " + ub);
                            System.out.println();
                        }
                    case 3 ->                         {
                            System.out.print("Ingrese tipo (NORMAL/ESTUDIANTE/TERCERA_EDAD): ");
                            String tipoBus = tc.nextLine().trim().toUpperCase();
                            int cant = 0;
                            for (int i = 0; i < ventasCount; i++) {
                                if (tiposCliente[i].equalsIgnoreCase(tipoBus)) {
                                    System.out.println("-> #" + ids[i] + " | " + ubicaciones[i] +
                                            " | " + tiposCliente[i] + " | $" + Math.round(preciosFinales[i]));
                                    cant++;
                                }
                            }   if (cant == 0) System.out.println("Sin resultados para tipo " + tipoBus);
                            System.out.println();
                        }
                    default -> System.out.println("Opcion invalida");
                }
                }

                case 4 ->  { // eliminacion de entradas
                    System.out.println("=== ELIMINAR ENTRADA ===");
                    System.out.print("Ingrese el ID a eliminar: ");
                    String idTxt = tc.nextLine().trim();
                    int delId = -1;
                    try { delId = Integer.parseInt(idTxt); } catch (NumberFormatException e) {}

                    // Buscar indice
                    int idx = -1;
                    for (int i = 0; i < ventasCount; i++) {
                        if (ids[i] == delId) { idx = i; break; }
                    }
                    if (idx == -1) {
                        System.out.println("No existe la entrada #" + delId);
                    }

                    // Liberar asiento en el mapa
                    String ub = ubicaciones[idx]; // ej: C10
                    char filaChar = ub.charAt(0);
                    int num = Integer.parseInt(ub.substring(1));
                    int lf = filaChar - 'A';
                    int lc = num - 1;
                    ocupado[lf][lc] = false;

                    // Ajustar estadisticas 
                    totalVendidas--;
                    totalIngresos -= preciosFinales[idx];

                    // Compactar arrays
                    for (int i = idx; i < ventasCount - 1; i++) {
                        ids[i] = ids[i + 1];
                        ubicaciones[i] = ubicaciones[i + 1];
                        tiposCliente[i] = tiposCliente[i + 1];
                        preciosFinales[i] = preciosFinales[i + 1];
                    }
                    ventasCount--;

                    System.out.println("Entrada #" + delId + " eliminada y asiento " + ub + " liberado.");
                }

                case 5 ->  { // salir
                    salir = true;
                    System.out.println("Saliendo... Gracias por visitar " + nombreTeatro);
                }
            }

        } while (!salir);

        // Resumen final
        System.out.println("Total vendidas: " + totalVendidas +
                           " | Ingresos acumulados: $" + Math.round(totalIngresos));
    } //fin Main
} //fin clase