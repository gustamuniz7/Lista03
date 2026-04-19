public class Leao extends AnimalTerrestreAB{
    public Leao() {
        nome = "Leão";
        tipoAnimal = "Mamífero";
        habitat = "Savana";
        quantidadePatas = 4;
    }

    public void comer() {
        comidaIngerida += 5;
    }

    public void moverse() {
        caminhoPercorrido += 12;
    }

    public void dormir() {
        horasDormidas += 15;
    }
}
