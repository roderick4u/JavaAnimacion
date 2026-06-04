import java.awt.Color;
import static java.awt.Color.red;
import java.io.IOException;
import uwcse.graphics.GWindow;
import uwcse.graphics.Oval;
import uwcse.graphics.Rectangle;
import uwcse.graphics.Triangle;

/**
 * Este metodo sirve para crear al personaje principal de esta animacion (brazos,piernas,cabeza).
 */
public class Matrix {
    public Matrix (int x) {
        _cabeza1 = new Oval (120, 320, 60, 60, Color.BLACK, true);
        _cuerpo1 = new Rectangle(121, 380, 60, 120, Color.BLACK, true);
        _pierna1 = new Rectangle(121, 490, 27, 100, Color.BLACK, true);
        _pierna2 = new Rectangle(154, 490, 27, 100, Color.BLACK, true);
        _brazo1 = new Rectangle(104, 381, 27, 100, Color.BLACK, true);
        _brazo2 = new Rectangle(171, 381, 27, 100, Color.BLACK, true);
    }
    public void ponerMatrix(GWindow w) {
        /** Esto sirve para poder visualizar todo lo que se hizo anteriormente.*/
        
        _cabeza1.addTo(w);
        _cuerpo1.addTo (w);
        _pierna1.addTo (w);
        _pierna2.addTo (w);
        _brazo1.addTo (w); 
        _brazo2.addTo (w); 
    }
    /** Con esta funcion Matrix se mueve*/ 
    public void Move(GWindow w) throws InterruptedException {
        int abajo= 320;
        int torso=380;
        int leg=490;
        int arm=381;
        final int CANT=4;
        for (int i=0;i<CANT;i++){
            _cabeza1.moveTo(120,abajo);
            _cuerpo1.moveTo(121,torso); 
            _pierna1.moveTo(121, leg);
            _pierna2.moveTo(154,leg);
            _brazo1.moveTo(104, arm);
            _brazo2.moveTo (171,arm);
            arm+=50;
            abajo+=50;
            torso+=50;
            leg+=50;
            Thread.sleep(500);
        }
        
    }
        
     private Oval _cabeza1;
     private Rectangle _cuerpo1;
     private Rectangle _pierna1;
     private Rectangle _pierna2;
     private Rectangle _brazo1; 
     private Rectangle _brazo2; 
}
