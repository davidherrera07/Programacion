
import java.util.Scanner;

public class AnalizadorNumeros {

    // Constantes utilizadas en diferentes partes del programa.
    private static final Scanner ENTRADA = new Scanner(System.in);
    private static final String TITULO = "ANALIZADOR DE NUMEROS";
    private static final int OPCION_SALIR = 5;

    public static void main(String[] args) {

        int[] numeros = new int[0];
        int opcion;
        boolean hayNumeros = false;

        // El menu se repite hasta que el usuario elige salir.
        do {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {

                case 1:
                    numeros = introducirNumeros();
                    hayNumeros = true;
                    System.out.println(
                        "\nLos numeros se han guardado correctamente."
                    );
                    break;

                case 2:
                    if (hayNumeros) {
                        mostrarNumeros(numeros);
                    } else {
                        mostrarAvisoSinNumeros();
                    }
                    break;

                case 3:
                    if (hayNumeros) {
                        mostrarAnalisis(numeros);
                    } else {
                        mostrarAvisoSinNumeros();
                    }
                    break;

                case 4:
                    if (hayNumeros) {
                        int[] ordenados = ordenarNumeros(numeros);

                        System.out.println(
                            "\nNumeros ordenados de menor a mayor:"
                        );
                        mostrarNumeros(ordenados);
                    } else {
                        mostrarAvisoSinNumeros();
                    }
                    break;

                case OPCION_SALIR:
                    System.out.println(
                        "\nGracias por utilizar el " + TITULO + "."
                    );
                    break;

                default:
                    System.out.println(
                        "Opcion no valida. Elige un numero del 1 al 5."
                    );
            }

            System.out.println();

        } while (opcion != OPCION_SALIR);

        ENTRADA.close();
    }

    // Muestra las operaciones disponibles en el programa.
    public static void mostrarMenu() {

        System.out.println("====================================");
        System.out.println("       " + TITULO);
        System.out.println("====================================");
        System.out.println("1. Introducir numeros");
        System.out.println("2. Mostrar numeros introducidos");
        System.out.println("3. Analizar numeros");
        System.out.println("4. Mostrar numeros ordenados");
        System.out.println("5. Salir");
        System.out.println("====================================");
    }

    /*
     * Solicita un numero entero y repite la peticion
     * mientras la entrada no sea valida.
     */
    public static int leerEntero(String mensaje) {

        int numero;
        boolean entradaValida = false;

        do {
            System.out.print(mensaje);

            if (ENTRADA.hasNextInt()) {

                numero = ENTRADA.nextInt();
                ENTRADA.nextLine();

                entradaValida = true;

            } else {

                System.out.println(
                    "Error: debes introducir un numero entero."
                );

                ENTRADA.nextLine();
                numero = 0;
            }

        } while (!entradaValida);

        return numero;
    }

    // Pide la cantidad de numeros y los almacena en un array.
    public static int[] introducirNumeros() {

        int cantidad;

        do {
            cantidad = leerEntero(
                "Cuantos numeros quieres introducir? "
            );

            if (cantidad <= 0) {
                System.out.println(
                    "La cantidad debe ser mayor que cero."
                );
            }

        } while (cantidad <= 0);

        int[] datos = new int[cantidad];

        for (int i = 0; i < datos.length; i++) {

            datos[i] = leerEntero(
                "Introduce el numero " + (i + 1) + ": "
            );
        }

        return datos;
    }

    // Muestra todos los elementos del array.
    public static void mostrarNumeros(int[] datos) {

        System.out.print("Numeros: ");

        for (int i = 0; i < datos.length; i++) {

            System.out.print(datos[i]);

            if (i < datos.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }

    // Devuelve la cantidad de numeros pares.
    public static int contarPares(int[] datos) {

        int contador = 0;

        for (int numero : datos) {

            if (numero % 2 == 0) {
                contador++;
            }
        }

        return contador;
    }

    // Devuelve la cantidad de numeros impares.
    public static int contarImpares(int[] datos) {

        int contador = 0;

        for (int numero : datos) {

            if (numero % 2 != 0) {
                contador++;
            }
        }

        return contador;
    }

    // Devuelve la cantidad de numeros positivos.
    public static int contarPositivos(int[] datos) {

        int contador = 0;

        for (int numero : datos) {

            if (numero > 0) {
                contador++;
            }
        }

        return contador;
    }

    // Devuelve la cantidad de numeros negativos.
    public static int contarNegativos(int[] datos) {

        int contador = 0;

        for (int numero : datos) {

            if (numero < 0) {
                contador++;
            }
        }

        return contador;
    }

    // Devuelve la cantidad de ceros.
    public static int contarCeros(int[] datos) {

        int contador = 0;

        for (int numero : datos) {

            if (numero == 0) {
                contador++;
            }
        }

        return contador;
    }

    // Calcula y devuelve la suma de todos los elementos.
    public static int calcularSuma(int[] datos) {

        int suma = 0;

        for (int numero : datos) {
            suma += numero;
        }

        return suma;
    }

    // Calcula la media aritmetica de los numeros.
    public static double calcularMedia(int[] datos) {

        return (double) calcularSuma(datos) / datos.length;
    }

    // Muestra todos los resultados del analisis.
    public static void mostrarAnalisis(int[] datos) {

        System.out.println(
            "\n========== RESULTADOS DEL ANALISIS =========="
        );

        System.out.println("Cantidad total: " + datos.length);
        System.out.println("Numeros pares: " + contarPares(datos));
        System.out.println("Numeros impares: " + contarImpares(datos));
        System.out.println("Numeros positivos: " + contarPositivos(datos));
        System.out.println("Numeros negativos: " + contarNegativos(datos));
        System.out.println("Ceros: " + contarCeros(datos));
        System.out.println("Suma total: " + calcularSuma(datos));

        System.out.printf(
            "Media: %.2f%n",
            calcularMedia(datos)
        );

        System.out.println(
            "============================================="
        );
    }

    /*
     * Devuelve una copia del array ordenada de menor a mayor.
     * El array original no se modifica.
     */
    public static int[] ordenarNumeros(int[] datos) {

        int[] ordenados = new int[datos.length];

        // Copiamos los datos para conservar el array original.
        for (int i = 0; i < datos.length; i++) {
            ordenados[i] = datos[i];
        }

        // Ordenacion burbuja: compara elementos consecutivos.
        for (int i = 0; i < ordenados.length - 1; i++) {

            for (int j = 0;
                 j < ordenados.length - 1 - i;
                 j++) {

                if (ordenados[j] > ordenados[j + 1]) {

                    int auxiliar = ordenados[j];

                    ordenados[j] = ordenados[j + 1];

                    ordenados[j + 1] = auxiliar;
                }
            }
        }

        return ordenados;
    }

    // Avisa cuando se intenta operar sin introducir datos.
    public static void mostrarAvisoSinNumeros() {

        System.out.println(
            "Primero debes introducir los numeros (opcion 1)."
        );
    }
}
