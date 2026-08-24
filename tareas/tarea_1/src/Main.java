import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String archivo = "datos_redes_sociales (1).csv";

        String[][] datos = new String[20][15];
        int totalFilas = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] valores = linea.split(",");
                for (int i = 0; i < valores.length; i++) {
                    datos[totalFilas][i] = valores[i].trim();
                }
                totalFilas++;
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo. Verifica que el nombre y ruta sean correctos.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- 1. Diferencia de Seguidores en Twitter ---");
        int filaTwitterSeg = buscarFila(datos, totalFilas, "TWITTER", "SEGUIDORES (FOLLOWERS)");
        if (filaTwitterSeg != -1) {
            int seguidoresEnero = Integer.parseInt(datos[filaTwitterSeg][3]);
            int seguidoresJunio = Integer.parseInt(datos[filaTwitterSeg][8]);
            System.out.println("Diferencia (Enero - Junio): " + (seguidoresJunio - seguidoresEnero));
        }

        System.out.println("\n--- 2. Visualizaciones de YouTube ---");
        int filaYoutubeVis = buscarFila(datos, totalFilas, "YOUTUBE", "VISUALIZACIONES");

        System.out.print("Ingresa el primer mes (ej. enero): ");
        String mes1 = scanner.nextLine().toLowerCase();
        System.out.print("Ingresa el segundo mes (ej. junio): ");
        String mes2 = scanner.nextLine().toLowerCase();

        int colMes1 = obtenerColumnaMes(mes1);
        int colMes2 = obtenerColumnaMes(mes2);

        if (filaYoutubeVis != -1 && colMes1 != -1 && colMes2 != -1) {
            int vistasMes1 = Integer.parseInt(datos[filaYoutubeVis][colMes1]);
            int vistasMes2 = Integer.parseInt(datos[filaYoutubeVis][colMes2]);
            int diferenciaVistas = Math.abs(vistasMes2 - vistasMes1);
            System.out.println("Diferencia de visualizaciones entre " + mes1 + " y " + mes2 + ": " + diferenciaVistas);
        } else {
            System.out.println("Error: Asegúrate de escribir bien los meses.");
        }

        System.out.println("\n--- 3. Promedio de Crecimiento (Enero a Junio) ---");
        int filaCrecimientoFb = buscarFila(datos, totalFilas, "FACEBOOK", "CRECIMIENTO (seguidores)");
        int filaCrecimientoTw = buscarFila(datos, totalFilas, "TWITTER", "CRECIMIENTO DE FOLLOWERS");

        System.out.println("Promedio Facebook: " + calcularPromedio(datos, filaCrecimientoFb, 3, 8));
        System.out.println("Promedio Twitter: " + calcularPromedio(datos, filaCrecimientoTw, 3, 8));

        System.out.println("\n--- 4. Promedio de 'Me Gusta' (Enero a Junio) ---");
        int filaLikesFb = buscarFila(datos, totalFilas, "FACEBOOK", "ME GUSTA EN PUBLICACIONES");
        int filaLikesTw = buscarFila(datos, totalFilas, "TWITTER", "ME GUSTA");
        int filaLikesYt = buscarFila(datos, totalFilas, "YOUTUBE", "ME GUSTA");

        System.out.println("Promedio Facebook: " + calcularPromedio(datos, filaLikesFb, 3, 8));
        System.out.println("Promedio Twitter: " + calcularPromedio(datos, filaLikesTw, 3, 8));
        System.out.println("Promedio YouTube: " + calcularPromedio(datos, filaLikesYt, 3, 8));

        scanner.close();
    }

    public static int buscarFila(String[][] datos, int totalFilas, String redSocial, String concepto) {
        for (int i = 0; i < totalFilas; i++) {
            if (datos[i][0] != null && datos[i][0].equalsIgnoreCase(redSocial) &&
                    datos[i][1] != null && datos[i][1].equalsIgnoreCase(concepto)) {
                return i;
            }
        }
        return -1;
    }

    public static double calcularPromedio(String[][] datos, int fila, int colInicio, int colFin) {
        if (fila == -1) return 0.0;
        double suma = 0;
        int conteo = 0;
        for (int i = colInicio; i <= colFin; i++) {
            suma += Integer.parseInt(datos[fila][i]);
            conteo++;
        }
        return suma / conteo;
    }

    public static int obtenerColumnaMes(String mes) {
        switch (mes) {
            case "enero": return 3;      case "febrero": return 4;
            case "marzo": return 5;      case "abril": return 6;
            case "mayo": return 7;       case "junio": return 8;
            case "julio": return 9;      case "agosto": return 10;
            case "septiembre": return 11; case "octubre": return 12;
            case "noviembre": return 13; case "diciembre": return 14;
            default: return -1;
        }
    }
}