package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.ToIntFunction;

public class SortTimer {


    public static long medirMergeSort(Videojuego[] arreglo, Comparator<Videojuego> comparador) {
        Videojuego[] copia = arreglo.clone();
        long startTime = System.nanoTime();
        
        mergeSort(copia, 0, copia.length - 1, comparador);
        
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    private static void mergeSort(Videojuego[] arr, int left, int right, Comparator<Videojuego> comparador) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid, comparador);
            mergeSort(arr, mid + 1, right, comparador);
            merge(arr, left, mid, right, comparador);
        }
    }

    private static void merge(Videojuego[] arr, int left, int mid, int right, Comparator<Videojuego> comparador) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Videojuego[] L = new Videojuego[n1];
        Videojuego[] R = new Videojuego[n2];

        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (comparador.compare(L[i], R[j]) <= 0) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static long medirQuickSort(Videojuego[] arreglo, Comparator<Videojuego> comparador) {
        Videojuego[] copia = arreglo.clone();
        long startTime = System.nanoTime();
        
        quickSort(copia, 0, copia.length - 1, comparador);
        
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    private static void quickSort(Videojuego[] arr, int low, int high, Comparator<Videojuego> comparador) {
        if (low < high) {
            int pi = partition(arr, low, high, comparador);
            quickSort(arr, low, pi - 1, comparador);
            quickSort(arr, pi + 1, high, comparador);
        }
    }

    private static int partition(Videojuego[] arr, int low, int high, Comparator<Videojuego> comparador) {
        Videojuego pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (comparador.compare(arr[j], pivot) <= 0) {
                i++;
                Videojuego temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Videojuego temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static long medirSelectionSort(Videojuego[] arreglo, Comparator<Videojuego> comparador) {
        Videojuego[] copia = arreglo.clone();
        long startTime = System.nanoTime();

        int n = copia.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (comparador.compare(copia[j], copia[minIdx]) < 0) {
                    minIdx = j;
                }
            }
            Videojuego temp = copia[minIdx];
            copia[minIdx] = copia[i];
            copia[i] = temp;
        }

        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public static long medirShellSort(Videojuego[] arreglo, Comparator<Videojuego> comparador) {
        Videojuego[] copia = arreglo.clone();
        long startTime = System.nanoTime();

        int n = copia.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Videojuego temp = copia[i];
                int j = i;
                while (j >= gap && comparador.compare(copia[j - gap], temp) > 0) {
                    copia[j] = copia[j - gap];
                    j -= gap;
                }
                copia[j] = temp;
            }
        }

        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public static long medirRadixSort(Videojuego[] arreglo, ToIntFunction<Videojuego> keyExtractor) {
        Videojuego[] copia = arreglo.clone();
        long startTime = System.nanoTime();

        int n = copia.length;
        if (n == 0) return 0L;

        int[] keys = new int[n];
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int k = keyExtractor.applyAsInt(copia[i]);
            keys[i] = k;
            if (k < min) min = k;
        }

        long offset = 0;
        if (min < 0) offset = - (long) min;
        for (int i = 0; i < n; i++) keys[i] = (int) (keys[i] + offset);

        Videojuego[] aux = new Videojuego[n];
        int[] auxKeys = new int[n];

        final int RADIX = 256;
        int[] count = new int[RADIX];

        for (int shift = 0; shift < 32; shift += 8) {
            Arrays.fill(count, 0);
            for (int i = 0; i < n; i++) {
                int bucket = (keys[i] >>> shift) & 0xFF;
                count[bucket]++;
            }
            int sum = 0;
            for (int i = 0; i < RADIX; i++) {
                int t = count[i];
                count[i] = sum;
                sum += t;
            }
            for (int i = 0; i < n; i++) {
                int bucket = (keys[i] >>> shift) & 0xFF;
                int pos = count[bucket]++;
                aux[pos] = copia[i];
                auxKeys[pos] = keys[i];
            }
            System.arraycopy(aux, 0, copia, 0, n);
            System.arraycopy(auxKeys, 0, keys, 0, n);
        }

        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public static long medirArraysSort(Videojuego[] arreglo, Comparator<Videojuego> comparador) {
        Videojuego[] copia = arreglo.clone();
        long startTime = System.nanoTime();
        Arrays.sort(copia, comparador);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public static long medirArraysParallelSort(Videojuego[] arreglo, Comparator<Videojuego> comparador) {
        Videojuego[] copia = arreglo.clone();
        long startTime = System.nanoTime();
        Arrays.parallelSort(copia, comparador);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }
}
