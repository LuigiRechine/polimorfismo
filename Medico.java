package polimorfismo;

public class Medico extends ProfissionalSaude{
	private String crm = "CRM-SP 2345567";
	
	public Medico(String nome, String especialidade, int valorConsulta, String data) {
		super(nome, especialidade, valorConsulta, data);
	}
	
	@Override
	public void agendarConsulta(String nome, String especialidade, int valorConsulta, String data) {
		System.out.printf("Consulta agendada para %s com o médico %s %s(Documento crm: %s). Valor a pagar: R$%d.00", data, especialidade, nome, crm, valorConsulta);
	}
}
