// < LOGICA >------------------------------------------------------------------------------------------
package logic;

import gui.UI;
import gui.UI_controlador;

public class Logic {
    // Atributos
    private Logic_controlador lgc_c;
    private static String ultValor = "0";
    
    // Constructores
    public Logic(){}
    
    // Get & Set
    public void setLogic_controlador(Logic_controlador lgc_c){    this.lgc_c = lgc_c; }
    public String getUltValor(){    return ultValor;    }
    
    // Metodos
    public void on(UI ui){
        ui.setVisible(true);
        ui.setLocationRelativeTo(null);
    }
    
    public void off(UI ui){
        ui.dispose();
        System.exit(0);
    }
    
    public String concatNumero(String cadena,char c){
        // si el ultimo Resultado es diferente de 0 es que ya se hizo un calculo
        if(!(ultValor.equals("0")) && cadena.equals(ultValor)){
            cadena = "0";
        }
        
        // si la cadena == "0" y parametro c no es un punto setea cadena en 0
        if(cadena.equals("0") && cadena.length() == 1 && c != 'p'){
            cadena = Character.toString(c);
            return cadena;
        }else if(cadena.equals("0") && c == 'p'){
            cadena += ".";
            return cadena;
        }
        
        // si el btn es un punto comprueba que no exista ninguno otro punto 
        if(c == 'p'){
            boolean existePunto = false;
            for(char it : cadena.toCharArray()){
                // al encontrar una operacion significa que se leera otro numero y por tanto reseteamos al boolean para permitir otro punto
                if(it=='+' || it=='-' || it=='*' || it=='/'){
                    existePunto = false;
                }
                if(it == '.'){
                    existePunto = true;
                }
            }
            if(existePunto){
                return cadena;
            }else{
                return cadena += '.';
            }
        }
        
        cadena += Character.toString(c);
        return cadena;
    }
    
    public String borrarAll(){
        String cadena = "0";
        return cadena;
    }
    
    public String borrarUlt(String cadena){
        //si la cadena empeiza por E es un error la reinicia a 0
        if(cadena.charAt(0) =='E'){ cadena = "0";   }
        
        //si la cadena solo tenia un digito regresa a 0 como valor por default
        if(cadena.length() == 1){   return cadena = "0";    }
        
        cadena = cadena.substring(0, cadena.length()-1);
        return cadena;
    }
    
    public String concatOperacion(String cadena,char c){
        // Comprobar que sea posible concatenar una operacion; osea que no exista otra en caso true llamar =
        boolean existeOpe = false;
        
        
        for(char v : cadena.toCharArray()){
            if(v == '+' || v == '-' || v == '*' ||v == '/'){
                existeOpe = true;
                break;
            }
        }
        
        if(existeOpe){
            return cadena = resolverCadena(cadena);
        }
        
        switch(c){
            case 's' -> cadena += '+';
            case 'r' -> cadena += '-';
            case 'm' -> cadena += '*';
            case 'd' -> cadena += '/';
        }
        return cadena;
    }
    
    public String resolverCadena(String cadena){
        System.out.println("------------------------------");
        System.out.println("(M:resolverCadena)Cadena:"+cadena);
        String n1 = null,n2 = null;
        char op = 0;
        double num1,num2,R = 0;
        
        //desglosando la cadena 
        for(int i=0; i<cadena.length(); i++){
            op = cadena.charAt(i);
            System.out.println("");
            System.out.println("Iterando: ["+i+"]: "+op);
            if(op=='+' || op=='-' || op=='*' || op=='/'){
                n1 = cadena.substring( 0,i);
                System.out.println("n1:"+n1);
                n2 = cadena.substring(i+1);
                System.out.println("n2:"+n2);
                System.out.println("op:"+op);
                break; //finaliza la cadena ya tengo los datos que necesito     
            }
        }

        //Conversion a numeros
        num1 = Double.valueOf(n1);
        num2 = Double.valueOf(n2);
        
        //Comprobacion de diviciones por 0 y demas
        if(op == '/' && (num1 == 0 || num2 == 0)){
            return "Error: /0";
        }
        
        //Calculando segun el simbolo encontrado
        R = calcular(num1,num2,op);
        
        //verificamos si se puede eliminar el punto flotante sin perder datos
        int i = conversionSeguraEntero(Double.toString(R));
        if(i != 0){
            return Integer.toString(i);
        }// caso contrario seguimos la ruta original
        
        return Double.toString(R);
    }
    
    public int conversionSeguraEntero(String numeroS){
        System.out.println("Convirtiendo el String ["+numeroS+"] a int y double");
        
        double d = Double.parseDouble(numeroS);
        int i = (int)d;
        
        if(d == i){
            return i;
        }
        
        return 0;
    }
    
    public double calcular(double x,double y,char op){
        double R = 0;

        switch (op){
            case '+' -> R = x+y;
            case '-' -> R = x-y;
            case '*' -> R = x*y;
            case '/' -> R = x/y;
        }
        
        ultValor = Double.toString(R);
        return R;
    }
    
    // Inici las Instancias necesarias y las asigna para iniciar el programa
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
        ui_c.setText("0");
        lgc.on(ui);
    }
}
