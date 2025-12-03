// < CTRL UI > --------------------------------------------------------------------------------------------
package gui;

import logic.Logic_controlador;

public class UI_controlador {
    // Atributos
    private UI ui;
    private Logic_controlador lgc_c;
    
    // Constructores
    public UI_controlador(){}
    public UI_controlador(UI ui){   this.ui = ui;   }
    
    // Get & Set
    public void setLogic_controlador(Logic_controlador lgc_c){  this.lgc_c = lgc_c; }
    
    // Metodos
    public void pressedBtnOf(){
        lgc_c.pressedBtnOf(ui);
    }
    
    public void setTitle(String str){
        ui.setTitle(str);
    }
}
