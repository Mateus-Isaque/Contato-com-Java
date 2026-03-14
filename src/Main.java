import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Olá");
        System.out.println("Olá Mundo!");

        String nome = "Mateus";
        int idade = 18;
        float altura = 1.75f;
        boolean status = true;

        // Exibindo o conteúdo da variavel
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(status);

        // Trocando o conteudo da variavel
        idade = 31;
        nome = "Mateus Isaque";

        System.out.println(nome);
        System.out.println(idade);

        //Operadores matemáticos
        int a = idade + 1;
        int b = idade * 2;
        double c = idade / 2;
        int d = idade - 10;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);

        if (idade > 30) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

        System.out.println("--------------------");
        System.out.println(idade == 30);
        System.out.println(idade > 30);
        System.out.println(idade < 30);
        System.out.println(idade >= 30);
        System.out.println(idade <= 30);
        System.out.println(idade != 30);


        //operadores acumuladores
        idade = idade + 5;
        //ou
        idade += 5;
        System.out.println(idade);
        System.out.println("------------");

        //Operadores de incremento e decremento
        System.out.println(idade++);
        System.out.println(idade--);

        //Entrada de Dados
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o seu nome: ");
        nome = sc.nextLine();
        System.out.println("Olá"+nome+", Seja Bem-vindo!");

        System.out.println("Digite a sua idade: ");
        idade = sc.nextInt();
        //nextInt() obtem o valor do terminal e converte para numero inteiro

        System.out.println(idade);
    }
}