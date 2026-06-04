import java.awt.Color;
import static java.awt.Color.red;
import java.io.IOException;
import uwcse.graphics.GWindow;
import uwcse.graphics.Oval;
import uwcse.graphics.Rectangle;
import uwcse.graphics.Triangle;
/** Esto es para crear al personaje que va a disparar en la esquina de la escena
 * s
 * @author El Pibe
 */


public class PistoleroMalo {
    public PistoleroMalo(int x) {
    _cabeza2 = new Oval (1555, 380, 60, 60, Color.BLACK, true);
    _cuerpo2 = new Rectangle(1555, 440, 60, 120, Color.BLACK, true);
    _brazo2 = new Rectangle(1510, 440, 100, 27, Color.BLACK, true);
    _brazo3 = new Rectangle(1510, 434, 100, 27, Color.BLACK, true);
    _pistola1=new Rectangle (1512,430,10,16, Color.BLACK,true);
    _pistola2=new Rectangle (1490,430,37,12, Color.BLACK,true);
    _pierna3 = new Rectangle(1555, 555, 27, 100, Color.BLACK, true);
    _pierna4 = new Rectangle(1580, 555, 27, 100, Color.BLACK, true);
    
    
    }


    

 public void ponerPistoleroMalo(GWindow w) {
          
        /** Esto sirve para poder visualizar todo lo que se hizo anteriormente*/
        
        _cabeza2.addTo(w);  
        _cuerpo2.addTo (w);
        _brazo2.addTo (w);
        _brazo3.addTo (w);
        _pistola1.addTo (w);
        _pistola2.addTo (w);
        _pierna3.addTo (w);
        _pierna4.addTo (w);
        
 }


 private Oval _cabeza2;
 private Rectangle _cuerpo2;
 private Rectangle _brazo2;
 private Rectangle _pistola1;
 private Rectangle _pistola2;
 private Rectangle _brazo3;
 private Rectangle _pierna3;
 private Rectangle _pierna4;
    
}
