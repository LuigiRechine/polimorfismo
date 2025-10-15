package polimorfismo;

public class Dentista extends ProfissionalSaude{
	private String cro = "CRO-MG 54321";
	
	public Dentista(String nome, String especialidade, int valorConsulta, String data) {
		super(nome, especialidade, valorConsulta, data);
	}
	
	@Override
	public void agendarConsulta(String nome, String especialidade, int valorConsulta, String data) {
		System.out.printf("Consulta agendada para %s com o dentista %s %s(Documento cro: %s). Valor a pagar: R$%d.00", data, especialidade, nome, cro, valorConsulta);
	}
}