package polimorfismo;

public class Fisioterapeuta extends ProfissionalSaude{
	private String crefito = "CREFITO-7 567890-TO";
	
	public Fisioterapeuta(String nome, String especialidade, int valorConsulta, String data) {
		super(nome, especialidade, valorConsulta, data);
	}
	
	@Override
	public void agendarConsulta(String nome, String especialidade, int valorConsulta, String data) {
		System.out.printf("Consulta agendada para %s com o fisioterapeuta %s %s(Documento crefito: %s). Valor a pagar: R$%d.00", data, especialidade, nome, crefito, valorConsulta);
	}
}