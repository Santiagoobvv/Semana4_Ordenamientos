//Trabajo de Santiago Mayorga Mejia ing software 3 semestre
import java.util.Arrays;
import java.util.Random;

class main {

    // Este seria el metodo para generar un array de numeros aleatorios, es decir a el azar
    public static int[] generarArray(int tamaño, int min, int max) {
        Random rand = new Random();
        int[] arr = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            arr[i] = rand.nextInt(max - min + 1) + min;
        }
        return arr;
    }

    // Este seria el muy conocido algoritmo de burbuja
    //ordena los elementos de un array comparando pares adyacentes e intercambiándolos si están en el orden incorrecto.
    public static void burbuja(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Algoritmo de Selección (selection stort)
    //ordena una lista buscando el elemento más pequeño en cada pasada y colocándolo en su posición correcta.
    public static void seleccion(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // Algoritmo de Inserción (insertion sort)
    //ordena una lista insertando cada elemento en la posición correcta dentro de la parte ya ordenada.
    public static void insercion(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Este vendria siendo el metodo para clonar un array y no modificar el original
    public static int[] clonarArray(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    // Este seria el metodo para imprimir un array, pero solo usando los 100 primeros elementos que pidio el profesor
    public static void imprimirArray(int[] arr) {
        int limite = Math.min(arr.length, 100);
        for (int i = 0; i < limite; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int[] numeros = generarArray(100, 1, 100);

        System.out.println("Array original:");
        imprimirArray(numeros);
        System.out.println();

        //metodo burbuja midiendo el tiempo en system.nanoTime que pidio el profesor

        int[] arrBurbuja = clonarArray(numeros);
        long inicio = System.nanoTime();
        burbuja(arrBurbuja);
        long fin = System.nanoTime();
        System.out.println("Burbuja ordenado:");
        imprimirArray(arrBurbuja);
        System.out.println("Tiempo Burbuja: " + (fin - inicio) + " ns\n");

        //metodo seleccion midiendo el tiempo en system.nanoTime que pidio el profesor

        int[] arrSeleccion = clonarArray(numeros);
        inicio = System.nanoTime();
        seleccion(arrSeleccion);
        fin = System.nanoTime();
        System.out.println("Selección ordenado:");
        imprimirArray(arrSeleccion);
        System.out.println("Tiempo Selección: " + (fin - inicio) + " ns\n");

        //metodo inserccion midiendo el tiempo en system.nanoTime que pidio el profesor

        int[] arrInsercion = clonarArray(numeros);
        inicio = System.nanoTime();
        insercion(arrInsercion);
        fin = System.nanoTime();
        System.out.println("Inserción ordenado:");
        imprimirArray(arrInsercion);
        System.out.println("Tiempo Inserción: " + (fin - inicio) + " ns\n");
    }
}

