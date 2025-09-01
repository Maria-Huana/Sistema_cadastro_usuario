public class Usuarios {

    private String name;
    private int idade;


    //construtor
    public Usuarios(String name, int idade){
        this.name = name;
        this.idade = idade;
    }

    public String usuarioCadastrado(){
        return ("Nome : "+name+ " " + "Idade : "+idade);
    }
}
