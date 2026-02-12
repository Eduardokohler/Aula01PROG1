public class Gato {

    public String nome;
    public String raca;
    public String cor_de_pelo;
    public String cor_de_olhos;
    public int idade;
    public boolean pedigree;

    public Gato() {

    }

    public void miar(){
        System.out.println(nome+" está miando!");
    }

    public void arranhar(String coisa){
        System.out.println(nome+" está Arranhando!"+ coisa);
    }

    public void comer(){
        System.out.println(nome+" está Comendo!");
    }
}
