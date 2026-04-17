public class Cachorro extends AnimalAB{

    public Cachorro(String nome) {
        super(nome);
    }

    @Override
    public void comer(double quantidadeComida) {
        this.totalComidaIngerida += quantidadeComida;
        System.out.println(nome + " comeu ração.");
    }

    @Override
    public void moverse(double distancia) {
        this.totalCaminhoPercorrido += distancia;
        System.out.println(nome + " correu atrás de uma bola.");
    }

    @Override
    public void dormir(double horasDormidas) {
        this.totalHorasDormidas += horasDormidas;
        System.out.println(nome + " dormiu na casinha.");
    }
}

