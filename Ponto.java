package Aula1_Exercicio10;

class Ponto {
    
    int x, y;
    
    double calcularDistancia(Ponto outroPonto) {
        int deltaX = x - outroPonto.x;
        int deltaY = y - outroPonto.y;
        return Math.sqrt(deltaX * deltaY * deltaY);
    }
}
