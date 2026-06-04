import java.awt.Color;
import static java.awt.Color.red;
import java.io.IOException;
import uwcse.graphics.GWindow;
import uwcse.graphics.Oval;
import uwcse.graphics.Rectangle;
import uwcse.graphics.Triangle;
/** Este metodo es para crear las balas */
public class Balas {
    public Balas (int x) {
        _bala1=new Rectangle (2690,431,8,6, Color.YELLOW,true);
        _bala2=new Rectangle (1980,437,8,6, Color.YELLOW,true);
        _bala3=new Rectangle (3680,431,8,6, Color.YELLOW,true);
    }
    /** Este metodo es para agregarlas*/
    public void ponerBalas(GWindow w) {
        _bala1.addTo (w);
        _bala2.addTo (w);
        _bala3.addTo (w);
        
    }
    /** Este es el metodo que hace que las balas se muevan.*/
    public void Movement(GWindow w) throws InterruptedException {
       for (int i = 0; i < 100; i++) {
            _bala1.moveTo(_bala1.getX() - i, _bala1.getY());
            _bala2.moveTo(_bala2.getX() - i, _bala2.getY());
            _bala3.moveTo(_bala3.getX() - i, _bala3.getY());
            Thread.sleep(100);
       }
       
}

private Rectangle _bala1;
private Rectangle _bala2; 
private Rectangle _bala3; 


}
