public class Principal {

    public static void main(String[] args) {
        Gato g1 = new Gato(); //Objeto
        g1.nome = "Caua";
        g1.cor_de_olhos = "Azuis";
        g1.cor_de_olhos = "Preto";
        g1.idade = 2;
        g1.raca = "vira lata";
        g1.pedigree = false;

        g1.comer();

        Gato g2 = new Gato(); //Objeto
        g2.nome = "Meg";
        g2.cor_de_olhos = "Verde";
        g2.cor_de_olhos = "Branco";
        g2.idade = 4;
        g2.raca = "Poodle";
        g2.pedigree = true;

        g2.arranhar(" o "+g1.nome);
    }

}
