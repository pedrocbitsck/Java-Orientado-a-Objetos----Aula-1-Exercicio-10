package Aula1_Exercicio10;

public class Main {
       public static void main(String[] args){
           
        Ponto p1 = new Ponto();
        p1.x = 0;
        p1.y = 0;

        Ponto p2 = new Ponto();
        p2.x = 3;
        p2.y = 4;

        System.out.println("Distância entre p1 e p2: " + p1.calcularDistancia(p2));
    }
}