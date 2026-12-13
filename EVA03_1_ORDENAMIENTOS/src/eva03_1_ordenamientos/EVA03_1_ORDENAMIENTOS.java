package eva03_1_ordenamientos;

public class EVA03_1_ORDENAMIENTOS {

    public static void main(String[] args) {
        int[] original, selection, insertion, bubble;
        long ini, fin, tiempo;
        original = new int[10];
        //llenamos el arreglo
        llenar(original);
        System.out.println("----------ARREGLO ORIGINAL-----------");
        imprimir(original);
        System.out.println("-------SELECTION SORT---------");
        selection = copiar(original);
        ini = System.nanoTime();
        selectionSort(selection);
        fin = System.nanoTime();
        tiempo= fin-ini;
        imprimir(selection);
        System.out.println("Selection Sort = " + tiempo);
        System.out.println("----------INSERTION SORT-----------");
        insertion = copiar(original);
        ini = System.nanoTime();
        InsertionSort(insertion);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(insertion);
        System.out.println("Insertion Sort = " + tiempo);
        System.out.println("----------BUBBLE SORT-----------");
        bubble = copiar(original);
        ini = System.nanoTime();
        BubbleSort(bubble);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(bubble);
        System.out.println("Bubble Sort = " + tiempo);
    }
    public static void llenar(int[]arreglo ){
        for(int i = 0; i<arreglo.length;i++){
        arreglo[i] = (int)(Math.random()*100);
    }}
    public static void imprimir(int[]arreglo ){
        for(int i = 0; i<arreglo.length;i++){
            System.out.println("[" +arreglo[i]+"]" );
    }
        System.out.println("");
    }
    
    public static int[]copiar(int[] arreglo){
        int resu[]=new int[arreglo.length];
        for(int i=0; i< arreglo.length; i++){
            resu[i] = arreglo[i];
        }
        return resu;
    }
    //METODOS DE ORDENAMIENTO
    //SELECTOR SORT
    //O(N2)
    public static void selectionSort(int[]arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            int min = i;//CUANDO EMPIEZO, EL MAS PEQUEÑO ES EL PRIMER ELEMENTO
            for(int j = i+1; j < arreglo.length; j++){//BUSCA EL DATO MAS PEQUEÑO
                if(arreglo[min] > arreglo[j])
                    min = j;                 //NUEVO MINIMO
            }
        
        //INTERCAMBIO O SWAP
        int temp = arreglo[min];
        arreglo[min] = arreglo[i];
        arreglo[i] = temp;//NUEVO MINIMO
        }
    }
    public static void InsertionSort(int[] arreglo){
        for(int i = 1; i < arreglo.length; i++){
            int actual  = arreglo[i];
            int j = i -1;
            
            while (j >= 0 && arreglo[j] > actual){
            arreglo[j+1] = arreglo[j];
            j--;
        }
            arreglo[j + 1]= actual;
        }
    }
    //EL PERO DE TODOS
    //O(N2)
    //TIENE LO PERO DE LOS ALOGRITMOS ANTERIORES
    //INTERCAMBIA MUCHO
    //TENTADOR: ES EL MAS SENCILLO
    public static void BubbleSort(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length-1; j++) {
                if(arreglo[j] > arreglo[j +1]){
                int temp = arreglo[j];
                arreglo[j] = arreglo[j+1];
                arreglo[j+1] = temp;
                }
                }
            }
        }
    public static void QuickSort(int[]arreglo){
        quickSortRec(arreglo, 0, arreglo.length-1);
    }
    private static void quickSortRec(int[] arreglo, int ini, int fin){
        /*SELEECION PIVOTE --> CUALQUIERA. NOSOTROS EL 1ER ELEMENTO
        UN CICLO QUE SE REPITE MIENTRAS LOS INDICES NO SE CRUCEN
            UN CICLO QUE BUSQUE EL ELEMENTO MAYOR AL PIVOTE
            UN CICLO QUE BUSQUE UN ELEMENTO MENOR AL PIVOTE
            SI NO SE CRUZAN:
                INTERCAMBIAR LOS ELEMENTOS:
            SI SE CRUZAN:
                INTERCAMBIAR EL PIVOTE CON EL ELEMENTO DE LA IZQUIERDA
                TERMINAR CICLO PRINCIPAL
        LLAMADAS RECURIVAS A CADA LADO DEL PIVOTE
        */
        if(ini < fin){
        int pivote = particion(arreglo, ini, fin);
        quickSortRec(arreglo, ini, pivote +1);
        quickSortRec(arreglo, pivote + 1, fin);
    }
        
    }
    private static int particion(int[] arreglo, int ini, int fin){
        int pivote = arreglo[ini];
        int tooBig = ini + 1;
        int tooSmall= fin;
        while(tooBig <= tooSmall){
        while(tooBig > ini && arreglo[tooBig] <= pivote){
            tooBig++;
        }
        while(tooSmall > ini && arreglo[tooSmall] <= pivote){
            tooSmall--;
    }
        if(tooBig < tooSmall){
            int temp = arreglo[tooBig];
            arreglo[tooBig] = arreglo[tooSmall];
            arreglo[tooSmall] = temp;
        }
    }
        int temp = arreglo[ini];
        arreglo[ini] = arreglo[tooSmall];
        arreglo[tooSmall] = temp;
        return tooSmall;
        
        
    }
}
    

   
