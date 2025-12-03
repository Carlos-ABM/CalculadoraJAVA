// < LOGICA >------------------------------------------------------------------------------------------
package logic;

import gui.UI;
import gui.UI_controlador;

public class Logic {
    // Atributos
    private Logic_controlador lgc_c;
    
    // Constructores
    public Logic(){}
    
    // Get & Set
    public void setLogic_controlador(Logic_controlador lgc_c){    this.lgc_c = lgc_c; }
    
    // Metodos
    public void on(UI ui){
        ui.setVisible(true);
        ui.setLocationRelativeTo(null);
    }
    
    public void off(UI ui){
        ui.dispose();
        System.exit(0);
    }
    
    public static void main(String[] args){
        //clases principales
        Logic lgc = new Logic();
        UI ui = new UI();
        
        //controladores
        Logic_controlador lgc_c = new Logic_controlador(lgc);
        lgc.setLogic_controlador(lgc_c);//lgc necesitaba uan ref a su controlador
        UI_controlador ui_c = new UI_controlador(ui);
        ui.setUI_controlador(ui_c); //ui necesitaba una ref a su controlador
        
        //los controladores necesitan una referencia mutua 
        lgc_c.setUI_controlador(ui_c);
        ui_c.setLogic_controlador(lgc_c);
        
        //Iniciando la app
        ui_c.setTitle("Calculadora");
        lgc.on(ui);
    }
}
