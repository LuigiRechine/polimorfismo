package polimorfismo;

public class PrincipalFuncionario {

	public static void main(String[] args) {
		Horista horista = new Horista(2, "Marco", "(15)998555298", 12345, "Rua dos bobos");
		System.out.println("Salário de horista é: R$" + horista.calcularSalario(50, 40));
		
		Jornada jornada = new Jornada(2, "Marco", "(15)998555298", 12345, "Rua dos bobos");
		System.out.println(jornada.calcularSalario(1000, 0));
		
		ConsultorPj consultorPj = new ConsultorPj(2, "Marco", "(15)998555298", 12345, "Rua dos bobos");
		System.out.println(consultorPj.calcularSalario(12000, 1000));
	}

}