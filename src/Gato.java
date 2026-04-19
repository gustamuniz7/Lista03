public class Gato extends AnimalTerrestreAB{

    public Gato() {
        nome = "Gato";
        tipoAnimal = "Mamífero";
        habitat = "Terra";
        quantidadePatas = 4;
    }

    public void comer() {
        comidaIngerida += 1;
    }

    public void moverse() {
        caminhoPercorrido += 8;
    }

    public void dormir() {
        horasDormidas += 12;
    }
}
