public class Peixe extends AnimalMarinhoAB{
    public Peixe() {
        nome = "Peixe";
        tipoAnimal = "Aquático";
        habitat = "Mar";
    }

    public void comer() {
        comidaIngerida += 1;
    }

    public void moverse() {
        caminhoPercorrido += 20;
    }

    public void dormir() {
        horasDormidas += 6;
    }
}
