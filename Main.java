class Motor {
    int potencia = 150;
}

class Carro {
    Motor motor = new Motor();

    void mostrar() {
        System.out.println("Potencia do motor: " + motor.potencia);
    }
}


class Professor {
    String nome;

    Professor(String nome) {
        this.nome = nome;
    }
}

class Escola {
    Professor professor;

    Escola(Professor professor) {
        this.professor = professor;
    }

    void mostrar() {
        System.out.println("Professor: " + professor.nome);
    }
}


class Servico {
    void executar() {
        System.out.println("Servico realizado");
    }
}

class Cliente {
    void pedirServico(Servico servico) {
        servico.executar();
    }
}


class Veiculo {

    void buzinar() {
        System.out.println("Bi Bi");
    }
}


class Trator extends Veiculo {

    String marca;
    int ano;

    Trator(String marca, int ano) {
        this.marca = marca;
        this.ano = ano;
    }

    @Override
    void buzinar() {
        System.out.println("Buzina do trator");
    }
}


public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro();
        carro.mostrar();

        Professor p = new Professor("Jose");
        Escola escola = new Escola(p);
        escola.mostrar();

        Cliente cliente = new Cliente();
        Servico servico = new Servico();
        cliente.pedirServico(servico);

        Trator trator = new Trator("Valtra", 2020);
        System.out.println(trator.marca);
        System.out.println(trator.ano);
        trator.buzinar();
    }
}