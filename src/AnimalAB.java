public abstract class AnimalAB implements AnimalIF{
        protected String nome;
        protected double totalComidaIngerida = 0;
        protected double totalCaminhoPercorrido = 0;
        protected double totalHorasDormidas = 0;

        public AnimalAB(String nome){
            this.nome = nome;
        }

    @Override
    public abstract void comer(double quantidadeComida) {

    }

    @Override
    public abstract void moverse(double distancia) {

    }

    @Override
    public abstract void dormir(double horasDormidas) {

    }
    public void exibirStatus() {
        System.out.println(nome + " -> Combeu: " + totalComidaIngerida + "kg | Moveu: " + totalCaminhoPercorrido + "km | Dormiu: " + totalHorasDormidas + "h");
    }

}
