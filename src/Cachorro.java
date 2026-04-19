public class Cachorro extends AnimalTerrestreAB{

    public Cachorro() {
        nome = "Cachorro";
        tipoAnimal = "Mamífero";
        habitat = "Terra";
        quantidadePatas = 4;
    }

    public void comer() {
        comidaIngerida += 2;
    }

    public void moverse() {
        caminhoPercorrido += 10;
    }

    public void dormir() {
        horasDormidas += 8;
    }

}

