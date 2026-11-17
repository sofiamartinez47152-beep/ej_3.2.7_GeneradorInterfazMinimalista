public class Main {
    public static void main(String[] args){
        System.out.println("\nInicializando framework en Modo Escritorio...");
        CreadorUI sistemaEscritorio = new CreadorEscritorio();
        sistemaEscritorio.construirInterfaz();

        System.out.println("\nInicializando framework en Modo Móvil...");
        CreadorUI sistemaMovil = new CreadorMovil();
        sistemaMovil.construirInterfaz();
    }
}