public class Elefante extends AnimalTerrestreAB{

    public Elefante() {
        nome = "Elefante";
        tipoAnimal = "Mamífero";
        habitat = "Savana";
        quantidadePatas = 4;
    }

    public void comer() {
        comidaIngerida += 10;
    }

    public void moverse() {
        caminhoPercorrido += 5;
    }

    public void dormir() {
        horasDormidas += 4;
    }
}
