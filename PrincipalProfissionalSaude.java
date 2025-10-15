package polimorfismo;

public class PrincipalProfissionalSaude {

	public static void main(String[] args) {
		Medico medico = new Medico("João", "otorrinolaringologista", 150, "24/10/2025");
		medico.agendarConsulta("João", "otorrinolaringologista", 150, "24/10/2025");
		
		Dentista dentista = new Dentista("Pedro", "de cáries", 110, "20/10/2025");
		System.out.println("\n");
		dentista.agendarConsulta("Pedro", "de Cáries", 110, "20/10/2025");
		
		Fisioterapeuta fisioterapeuta = new Fisioterapeuta("Thiago", "de reabilitação", 130, "30/10/2025");
		System.out.println("\n");
		fisioterapeuta.agendarConsulta("Thiago", "de reabilitação", 130, "30/10/2025");

	}

}
