
package estructurascontrolselectivas;

public class EstructurasSelectivas {//inicia clase
    
    //Metodo-funcion para conocer la estructura de control selectiva if 
    public void selectivaIf(){
        //declaracion de variable inicializada double decimal
        double calificacion=9.5;
        if (calificacion>=6.0) {//para condicion verdadera
            System.out.println("Aprobado tienes calificacion :"+calificacion);
        } else {//para condicion falsa
            System.out.println("REprobado tienes calificacion :"+calificacion);
        }//termina else
    }//termina funcion selectiva
    
     //Metodo-funcion para conocer la estructura de control selectiva switch
    public void selectivaSwitch(){
        int dia=2;
        switch (dia) {//inicia switch
            case 1:System.out.println("Seleccionate 1. Dia lunes");break;
            case 2:System.out.println("Seleccionate 2. Dia Martes");break;
            case 3:System.out.println("Seleccionate 3. Dia Miercoles");break;
            case 4:System.out.println("Seleccionate 4. Dia Jueves");break;
            case 5:System.out.println("Seleccionate 5. Dia Viernes");break;
            default:System.out.println("Opcion invalida tengo solo 1,2,3,4,5");break;
        }//termina switch
    }//termina funcion switch
    
    
    
    
}//termina clase
