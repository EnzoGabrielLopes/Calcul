package geometria;

import java.util.Scanner;

public class Calculadora {

private double lado;
private double altura;
private double base;
private double raio;
private int opcao;
//propiedades

public void menu() {
    System.out.println("calcular área do quadrado(1)");
    System.out.println("calcular área do retangulo(2)");
    System.out.println("calcular área do circulo(3)");
    System.out.println("Sair(4)");
    //menu

}


    public void executar(){
        Scanner a = new Scanner(System.in);

        while(true) {
            System.out.println("escolha uma opção");
            opcao = a.nextInt();

            switch(opcao){

            case 1:
                System.out.println("Digite o lado: ");
                lado = a.nextDouble();

                double AreaQ = lado * lado;
                System.out.println("Área do quadrado: " + AreaQ );
                break;
            
            
            case 2:
                System.out.println("Digite a base: ");
                base = a.nextDouble();

                System.out.println("Digite a altura: ");
                altura = a.nextDouble();

                double AreaR = base * altura;
                System.out.println("Área do retangulo: " + AreaR);
                break;


            case 3:
                System.out.println("Digite o raio: ");
                raio = a.nextDouble();

                double AreaC = (raio * raio) * 3.14;
                System.out.println("Area do circulo: " + AreaC);
                break;

            case 4: 
                System.out.println("Encerramento");
                a.close();
                return;
                


            default:
                System.out.println("Opção invalida");
                break;
            }

        }




    }


    
}
