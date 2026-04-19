public class Main {
    public static void main(String[] args) {

        Cachorro c = new Cachorro();
        c.comer();
        c.moverse();
        c.dormir();

        System.out.println("Animal: " + c.nome);
        System.out.println("Comida: " + c.comidaIngerida);
        System.out.println("Caminho: " + c.caminhoPercorrido);
        System.out.println("Horas dormidas: " + c.horasDormidas);
    }
}
