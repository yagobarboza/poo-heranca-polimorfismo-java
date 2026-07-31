package pjAula7;

public class Calculadora {
	public void mostrarResultado(OperacaoMatematica operacao, double x, double y) {
		System.out.println("Resultado é: " + operacao.calcular(x, y));
	}
	
	public static void main(String[] args) {
		Calculadora nova = new Calculadora();
		nova.mostrarResultado(new Soma(), 10, 5);
		nova.mostrarResultado(new Substracao(), 10, 5);
		nova.mostrarResultado(new Multiplicacao(), 10, 5);
		nova.mostrarResultado(new Divisao(), 10, 5);
	}
	
}