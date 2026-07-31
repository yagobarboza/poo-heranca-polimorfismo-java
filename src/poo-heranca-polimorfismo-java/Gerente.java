package pjAula7;

public class Gerente extends Funcionario {
	public double getBonus() {
		return 15;
	}
	public double getSalarioLiquido(Double ... descontos) {
		double salarioLiquido = getSalarioBase() * (1 + getBonus()/100);
		for (Double d : descontos) {
			salarioLiquido -= d;
		}
		return salarioLiquido;
	}
}
