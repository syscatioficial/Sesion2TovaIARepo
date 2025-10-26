
package estructurasdecontroliterativas;


public class EstructurasIterativas {//inicia clase
    
    //Metodo-funcion estrutructra de control for imprimir abcedario
    public void iterativaFor(){
        for (char letra = 'A'; letra <= 'Z'; letra++) {
            System.out.println("Letra es: "+letra);
        }
    }//termina metodo
    
    //Metodo-funcion estructura de control for-each imprimir datos arreglo
    //arreglo es un tipo de dato que permite almacenar millones de valores
    public void estructuraForEach(){
        //declaracion de un arreglo tipo entero
        //indexacion comenzar a contar desde cero en su primera posicion
        int arregloNumeros[]={3,2,100,500,1};
        for (int arregloNumero : arregloNumeros) {//inicia foreach
            System.out.println("Cantidad arreglo es : "+arregloNumero);
        }//termina foreach
    }//termina metodo
    
    //Metodo - funcion while repite hasta que se cumpla una condicion
    public void estructuraWhile(){
        int  contador=1;//variable de tipo entero inicializada en uno
        while (contador<=5) {  //inicia while          
            System.out.println("Numero es con while: "+contador);
            contador++;//contador incrementado por cada ciclo en unidad
        }//termina while 
    }//termina metodo
    
    
}//termina clase
