package pjAula7;

public class Teste {
	public static void main(String[] args) {
		Funcionario camila = new Gerente();
		Secretario william = new Secretario();
		
		william.setSalarioBase(8000d);
		camila.setSalarioBase(5000d);
		
		System.out.println("Salário Líquido " 
		+ 
		camila.getSalarioLiquido(200.0, 100.0, 13.5, 15.0));
		
		System.out.println("Salário Líquido " 
		+
		william.getSalarioLiquido(400d));
	}
}
