package atividade5;

public class PrincipalAnimais {

    public static void main(String[] args) {
        Dog dog = new Dog("Thor", 3);
        Cat cat = new Cat("Perebas", 4);

        System.out.printf("O cachorro %s faz: ", dog.getName());
        dog.emitirSom();
        System.out.printf("O gato %s faz: ", cat.getName());
        cat.emitirSom();
    }
}
