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
    public void pressedBtnOf(UI ui){
        lgc.off(ui);
    }
}
