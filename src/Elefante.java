public class Elefante extends AnimalAB{
    public Elefante(String nome) {
        super(nome);
    }

    @Override
    public void comer(double quantidadeComida) {
        this.totalComidaIngerida += quantidadeComida;
        System.out.println(nome + " comeu quilos de vegetação.");
    }

    @Override
    public void moverse(double distancia) {
        this.totalCaminhoPercorrido += distancia;
        System.out.println(nome + " caminhou pela savana.");
    }

    @Override
    public void dormir(double horasDormidas) {
        this.totalHorasDormidas += horasDormidas;
        System.out.println(nome + " dormiu em pé.");
    }
}
