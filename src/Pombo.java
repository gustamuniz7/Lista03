public class Pombo extends AnimalVoadorAB{
    public Pombo() {
        nome = "Pombo";
        tipoAnimal = "Ave";
        habitat = "Cidade";
        quantidadeAsas = 2;
        envergaduraAsa = 0.7;
    }

    public void comer() {
        comidaIngerida += 1;
    }

    public void moverse() {
        caminhoPercorrido += 15;
    }

    public void dormir() {
        horasDormidas += 8;
    }
}
