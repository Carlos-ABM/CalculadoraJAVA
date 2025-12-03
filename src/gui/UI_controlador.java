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
    public void setTitle(String str){   ui.setTitle(str);                      }
    public void setText(String str){    ui.setText(str);                            }
    
    public UI getUI(){              return this.ui;         }
    public String getTextDisplay(){ return ui.getText();    }
    
    // Metodos
    public void pressedBtn(char btn){
        lgc_c.pressedBtn(btn);
    } 
}
