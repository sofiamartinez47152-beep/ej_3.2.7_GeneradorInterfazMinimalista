public class CreadorMovil extends CreadorUI{
    @Override
    public ComponenteUI crearComponente(){
        return new BotonMovil(); //Fábrica especializada en componentes móviles
    }
}