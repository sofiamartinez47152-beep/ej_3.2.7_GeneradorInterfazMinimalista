public class CreadorEscritorio extends CreadorUI{
    @Override
    public ComponenteUI crearComponente(){
        return new BotonEscritorio(); //Fábrica especializada en componentes de escritorio
    }
}