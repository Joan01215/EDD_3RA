package proyecto_joan_alonso_25550488;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class Proyecto_Joan_Alonso_25550488 {

     public static void main(String[] args) throws IOException {
        int[] tamanos = {10, 50, 100, 500, 1000, 5000, 10000, 100000, 1000000};
        int lecturas = 10;
        String[] nombres = {"Selection", "Insertion", "Bubble", "Quick"};

        // OJO: Selection, Insertion y Bubble con 1,000,000 de elementos
        // pueden tardar HORAS. Para una prueba rapida cambia este numero
        // a 10000 y esos 3 se omiten en los tamanos mayores.
        int maxTamanoLentos = 1000000;

        // ARCHIVOS CSV (se guardan solos)
        PrintWriter archLecturas = new PrintWriter(new FileWriter("lecturas.csv"));
        PrintWriter archPromedios = new PrintWriter(new FileWriter("promedios.csv"));
        archLecturas.println("Algoritmo,Tamano,Lectura,Tiempo_ns");
        archPromedios.println("Tamano,Selection_ns,Insertion_ns,Bubble_ns,Quick_ns");

        // CALENTAMIENTO (se ordena un arreglo chico varias veces antes de medir)
        int[] prueba = new int[500];
        llenar(prueba);
        for (int i = 0; i < 20; i++) {
            selectionSort(copiar(prueba));
            InsertionSort(copiar(prueba));
            BubbleSort(copiar(prueba));
            QuickSort(copiar(prueba));
        }

        System.out.println("Iniciando pruebas...");

        for (int t = 0; t < tamanos.length; t++) {
            int tam = tamanos[t];

            // UN SOLO ARREGLO POR TAMANO: SIEMPRE SE ORDENAN LOS MISMOS VALORES
            int[] original = new int[tam];
            llenar(original);

            long[] suma = new long[4];

            for (int lec = 1; lec <= lecturas; lec++) {
                for (int a = 0; a < 4; a++) {

                    // a = 0, 1, 2 son los algoritmos lentos
                    if (a < 3 && tam > maxTamanoLentos) {
                        continue;
                    }

                    int[] copia = copiar(original);
                    long ini, fin, tiempo;

                    ini = System.nanoTime();
                    if (a == 0) {
                        selectionSort(copia);
                    } else if (a == 1) {
                        InsertionSort(copia);
                    } else if (a == 2) {
                        BubbleSort(copia);
                    } else {
                        QuickSort(copia);
                    }
                    fin = System.nanoTime();
                    tiempo = fin - ini;

                    suma[a] = suma[a] + tiempo;

                    if (!estaOrdenado(copia)) {
                        System.out.println("ERROR: " + nombres[a] + " no ordeno bien con " + tam + " elementos");
                    }

                    archLecturas.println(nombres[a] + "," + tam + "," + lec + "," + tiempo);
                    archLecturas.flush();
                }
            }

            // LINEA DE PROMEDIOS PARA ESTE TAMANO
            String linea = "" + tam;
            for (int a = 0; a < 4; a++) {
                linea = linea + ",";
                if (!(a < 3 && tam > maxTamanoLentos)) {
                    linea = linea + (suma[a] / lecturas);
                }
            }
            archPromedios.println(linea);
            archPromedios.flush();

            System.out.println("Completado tamano: " + tam);
        }

        archLecturas.close();
        archPromedios.close();
        System.out.println("Listo! Se generaron lecturas.csv y promedios.csv");
        System.out.println("Guardados en: " + new java.io.File("lecturas.csv").getAbsolutePath());
    }

    // ---------- METODOS AUXILIARES ----------

    // SIEMPRE LLENA CON LOS MISMOS VALORES (semilla fija 12345)
    // El rango es grande (0 a 999,999) para que casi no haya repetidos
    public static void llenar(int[] arreglo) {
        Random r = new Random(12345);
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = r.nextInt(1000000);
        }
    }

    public static int[] copiar(int[] arreglo) {
        int resu[] = new int[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            resu[i] = arreglo[i];
        }
        return resu;
    }

    public static boolean estaOrdenado(int[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i - 1] > arreglo[i]) {
                return false;
            }
        }
        return true;
    }

    // ---------- METODOS DE ORDENAMIENTO ----------

    // SELECTION SORT
    public static void selectionSort(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            int min = i; // CUANDO EMPIEZO, EL MAS PEQUENO ES EL PRIMER ELEMENTO
            for (int j = i + 1; j < arreglo.length; j++) { // BUSCA EL DATO MAS PEQUENO
                if (arreglo[min] > arreglo[j]) {
                    min = j; // NUEVO MINIMO
                }
            }
            // INTERCAMBIO O SWAP
            int temp = arreglo[min];
            arreglo[min] = arreglo[i];
            arreglo[i] = temp;
        }
    }

    // INSERTION SORT
    public static void InsertionSort(int[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            int actual = arreglo[i];
            int j = i - 1;

            while (j >= 0 && arreglo[j] > actual) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            arreglo[j + 1] = actual;
        }
    }

    // BUBBLE SORT
    public static void BubbleSort(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }

    // QUICK SORT (pivote = primer elemento, igual que en clase)
    public static void QuickSort(int[] arreglo) {
        quickSortRec(arreglo, 0, arreglo.length - 1);
    }

    private static void quickSortRec(int[] arreglo, int ini, int fin) {
        if (ini < fin) {
            int pivote = particion(arreglo, ini, fin);
            quickSortRec(arreglo, ini, pivote - 1);   // ANTES: pivote + 1 (error)
            quickSortRec(arreglo, pivote + 1, fin);
        }
    }

    private static int particion(int[] arreglo, int ini, int fin) {
        int pivote = arreglo[ini];
        int tooBig = ini + 1;
        int tooSmall = fin;
        while (tooBig <= tooSmall) {
            // BUSCA UN ELEMENTO MAYOR AL PIVOTE (sin salirse del arreglo)
            while (tooBig <= fin && arreglo[tooBig] <= pivote) {
                tooBig++;
            }
            // BUSCA UN ELEMENTO MENOR O IGUAL AL PIVOTE
            while (tooSmall > ini && arreglo[tooSmall] > pivote) {
                tooSmall--;
            }
            if (tooBig < tooSmall) {
                int temp = arreglo[tooBig];
                arreglo[tooBig] = arreglo[tooSmall];
                arreglo[tooSmall] = temp;
            }
        }
        // SE CRUZARON: INTERCAMBIA EL PIVOTE CON tooSmall
        int temp = arreglo[ini];
        arreglo[ini] = arreglo[tooSmall];
        arreglo[tooSmall] = temp;
        return tooSmall;
    }
}