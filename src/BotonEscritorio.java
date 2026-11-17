public class BotonEscritorio implements ComponenteUI{
    @Override
    public void renderizar(){
        System.out.println("Renderizando Botón: Geometría ancha, bordes rectos y barra de herramientas fija (Modo Escritorio).");
    }
    @Override
    public void interactuar(){
        System.out.println("Evento: Clic de cursor registrado sobre el botón de escritorio.");
    }
}