
package vista;
import estructurascontrolselectivas.EstructurasSelectivas;
import estructurasdecontroliterativas.EstructurasIterativas;
import java.util.Scanner;

public class Test {//inicia clase
    
    public static void menuGeneral(){//incia metodo menu
         int menu;//variable global tiene alcance entodos los metodos y estructuras de control 
        
        do{//inicia do para realizar - ciclar
             
System.out.println("Menu Estructuras de control Tovar"
                   + "\nSelecciona"
                   + "\n1.Selectivas"
                   + "\n2.Iterativas"
                   + "\n3.Salir"); 
        Scanner entradaMenu = new Scanner(System.in);//objeto para captura valores desde teclado
        menu=entradaMenu.nextInt();//guarda la opcion capturada en tipo de dato entero
        switch (menu) {//inicia switch
            case 1:
                //llamada del metodo selectivaIf() por medio de un objeto apuntador "a"
        EstructurasSelectivas a=new EstructurasSelectivas();
            a.selectivaIf();//invocacion de metodo
            a.selectivaSwitch();//invocacion de metodo
                break;
            case 2:
                 //llamada del metodo iterativaFor() por medio de un objeto apuntador "b"
        EstructurasIterativas b=new EstructurasIterativas();
            b.iterativaFor();//invocacion de metodo
            b.estructuraForEach();//invocacion de metodo
            b.estructuraWhile();//invocacion de metodo
                break;
            case 3:System.out.println("Finalizo programa!!!!!");break;
            default:System.out.println("¡Opcion invalida solo tengo 1,2,3!"); break;
        }//termina switch
        }while(menu!=3);//termina do - while
    }//termina metodo menu
    
    
    
    public static void main(String[] args) {//inicia main para llamar metodos-ejecitar
       
        menuGeneral();//invocacion de metodo
        
    }//termina main
    
    
}//termina clase
