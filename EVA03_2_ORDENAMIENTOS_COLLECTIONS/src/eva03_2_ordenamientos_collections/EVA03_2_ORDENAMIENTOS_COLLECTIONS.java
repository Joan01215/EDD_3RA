package eva03_2_ordenamientos_collections;

import java.util.Comparator;
import java.util.LinkedList;

public class EVA03_2_ORDENAMIENTOS_COLLECTIONS {

    public static void main(String[] args) {
       LinkedList<Integer> lista = new LinkedList<>();
       lista.add(500);
       lista.add(600);
       lista.add(300);
       lista.add(800);
       lista.add(100);
       lista.add(700);
       lista.add(900);
       
       //CREAMOS UN COMPARATOR
       Comparator comparator = new Comparator(){
           @Override
           public int compare(Object o1, Object o2){
               int val1= (int)o1;
               int val2= (int)o2;
               /*El compare regresa un valor entero, que significa:
               positivo ---> o1 es mayor
               cero -------> 01y 02
               negativo ---> o2 es maoyor
               */
               return val2 - val1;
           }
       };
               lista.sort(comparator);
               System.out.println(lista);
               
               LinkedList<String> datos = new LinkedList<>();
               datos.add("Hola");
               datos.add("");
               datos.add("Mundo");
               datos.add("!!!");
               
       Comparator comparator2 = new Comparator(){
            @Override
           public int compare(Object o1, Object o2){
               String cade1 = (String)o1;
               String cade2 = (String)o2;
               return cade2.compareTo(cade1);
           }
       };
    }
}
              

             
