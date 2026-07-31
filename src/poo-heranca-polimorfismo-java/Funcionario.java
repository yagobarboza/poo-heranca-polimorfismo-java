package pjAula7;

import java.util.Date;

public class Funcionario {
	
	private int matricula;
	private String nome;
	private Date dataAdmissao;
	private Date dataDemissao;
	private double salarioBase;
	private double descontos[];
	private double bonus = 10;
	
	
	public double getSalarioLiquido(Double ... descontos) {
		double salarioLiquido = salarioBase * (1 + bonus/100);
		for (Double d : descontos) {
			salarioLiquido -= d;
		}
		return salarioLiquido;
	}
	public int getMatricula() {
		return matricula;
	}
	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Date getDataAdmissao() {
		return dataAdmissao;
	}
	public void setDataAdmissao(Date dataAdmissao) {
		this.dataAdmissao = dataAdmissao;
	}
	public Date getDataDemissao() {
		return dataDemissao;
	}
	public void setDataDemissao(Date dataDemissao) {
		this.dataDemissao = dataDemissao;
	}
	public double getSalarioBase() {
		return salarioBase;
	}
	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}
	public double[] getDescontos() {
		return descontos;
	}
	public void setDescontos(double[] descontos) {
		this.descontos = descontos;
	}
	
	
	//..... Propriedades comuns
	

}
