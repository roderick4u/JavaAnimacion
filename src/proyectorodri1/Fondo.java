
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import uwcse.graphics.GWindow;
import uwcse.graphics.ImageShape;

/**
 * Este metodo sirve para extraer una imagen del package de imagenes y crea el
 * fondo que sera utilizado en el trailer .
 * @author Emiliano
 */
public class Fondo {

    public Fondo(int x, int y) throws IOException {
        try {
            _FondoP = ImageIO.read(this.getClass().getClassLoader().getResource("imagenes" + File.separator + Fondo));
            _fondo = new ImageShape(_FondoP, x, y);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Este metodo añade el fondo a la pantalla
     *
     * @param w
     */
    public void ponerFondo1(GWindow w) {

        _fondo.addTo(w);
    }

    private String Fondo = "Wall.jpg";
    private Image _FondoP;
    private ImageShape _fondo;
}
