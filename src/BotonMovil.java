public class BotonMovil implements ComponenteUI{
    @Override
    public void renderizar(){
        System.out.println("Renderizando Botón: Geometría compacta, botones grandes y bordes redondeados (Modo Móvil).");
    }
    @Override
    public void interactuar(){
        System.out.println("Evento: Toque táctil registrado sobre el botón móvil.");
    }
}