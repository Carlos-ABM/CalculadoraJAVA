// < CTRL LOGICA> --------------------------------------------------------------------------------------------
package logic;

import gui.UI;
import gui.UI_controlador;

public class Logic_controlador {
    // Atrubutos
    private Logic lgc;
    private UI_controlador ui_c;
    
    // Constructores
    public Logic_controlador(){}
    public Logic_controlador(Logic lgc){    this.lgc = lgc; }
    
    // Get & Set
    public void setUI_controlador(UI_controlador ui_c){ this.ui_c = ui_c;   }
    
    // Metodos
    public void pressedBtn(char btn){
        String str = ui_c.getTextDisplay();
        //revisamos que boton se presiono conswitch y llamamos a la logica correspondiente
        switch(btn){
            case 'f': // apagar
                lgc.off(ui_c.getUI());
                break;
            case 'c': // Borrar_todo
                ui_c.setText(lgc.borrarAll());
                break;
            case 'b': // Retroceder
                str = lgc.borrarUlt(str);
                ui_c.setText(str);
                break;
                
            // Operaciones-----------------------
            case 'd': // Dividir
                str = lgc.concatOperacion(str, btn);
                ui_c.setText(str);
                break;
            case 'm': // Multiplicar
                str = lgc.concatOperacion(str, btn);
                ui_c.setText(str);
                break;
            case 'r': // Restar
                str = lgc.concatOperacion(str, btn);
                ui_c.setText(str);
                break;
            case 's': // Sumar
                str = lgc.concatOperacion(str, btn);
                ui_c.setText(str);
                break;
            case 'i': // Igualdad
                str = lgc.resolverCadena(str);
                ui_c.setText(str);
                break;
            
            case 'p': // Punto
                str = lgc.concatNumero(str, btn);
                ui_c.setText(str);
                break;
                
            // Numeros---------------------------
            case '1':                
            case '2':                
            case '3':                 
            case '4':                 
            case '5':                 
            case '6':          
            case '7':             
            case '8':               
            case '9':                
            case '0':
                // le pide a la logica que actualize la cadena con el nuevo numero
                str = lgc.concatNumero(str,btn); 
                // devolvemos la nueva cadena a la ui_c para que se la pase al display
                ui_c.setText(str);
                break;
        }
    }
}
