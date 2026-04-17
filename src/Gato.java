public class Gato extends AnimalAB{

    public Gato(String nome) {
        super(nome);
    }

    @Override
    public void comer(double quantidadeComida) {
        this.totalComidaIngerida += quantidadeComida;
        System.out.println(nome + " comeu sachê.");
    }

    @Override
    public void moverse(double distancia) {
        this.totalCaminhoPercorrido += distancia;
        System.out.println(nome + " saltou pelo telhado.");
    }

    @Override
    public void dormir(double horasDormidas) {
        this.totalHorasDormidas += horasDormidas;
        System.out.println(nome + " dormiu no sofá.");
    }
}
