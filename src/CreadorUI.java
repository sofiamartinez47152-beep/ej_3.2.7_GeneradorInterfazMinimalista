public abstract class CreadorUI{
    public abstract ComponenteUI crearComponente(); //Metodo fábrica: Las subclases deciden la estética
    //Lógica central
    public void construirInterfaz(){
        System.out.println("Analizando resolución de pantalla y aplicando reglas de diseño...");
        ComponenteUI componente = crearComponente(); //Pide el componente compatible a la fábrica
        componente.renderizar(); //Ejecuta el renderizado bajo el contrato
        componente.interactuar(); //Simula la interacción del usuario
    }
}