import java.io.File;
import uwcse.io.Sound;

/**
 * Este metodo sirve para extraer un sonido de la carpeta sonidos
 * y crea un sonido para el fondo de la animacion */
public class SonidoMatrix {
        public SonidoMatrix(){
        _sonido = new Sound(this.getClass().getClassLoader().getResource("sonidos"+File.separator+Trinity));
        
}
    
    /**
     * Este metodo se encarga de reproducir el sonido .
     */
    public void empezar(){
    _sonido.getClip();
    _sonido.play();
        
}
private final Sound _sonido;
private final String Trinity= "Trinity.wav";
 }
