import java.awt.Color;
import java.io.IOException;
import uwcse.graphics.GWindow;
import uwcse.graphics.Rectangle;
/**Aqui usamos todos los metodos para hacer la animacion. */

public class AnimacionMatrix {
    public static void main(String[] args)throws InterruptedException, IOException{
        GWindow x = new GWindow(1600, 720);
        Matrix e = new Matrix (0); 
        Fondomatrix s = new Fondomatrix(0, 0);
        PistoleroMalo p = new PistoleroMalo (300);
        Balas b = new Balas(30);
        SonidoMatrix v = new SonidoMatrix();
        MissMe j= new MissMe(0,0);
        Rectangle c = new Rectangle(1, 1, x.getWindowWidth(), x.getWindowHeight(), Color.BLACK, true);
        
   
        
        s.ponerFondo(x);
        b.ponerBalas(x);
        p.ponerPistoleroMalo(x);
        e.ponerMatrix(x);
        v.empezar();
        b.Movement(x);
        e.Move(x);
        c.addTo(x);
        j.ponerMiss(x);

        
        
        
        
        
    }
    
   
}
