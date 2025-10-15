package polimorfismo;

public class ProfissionalSaude {
	private String nome;
	private String especialidade;
	private int valorConsulta;
	private String data;
	
	public ProfissionalSaude(String nome, String especialidade, int valorConsulta, String data){
		this.nome = nome;
		this.especialidade = especialidade;
		this.valorConsulta = valorConsulta;
		this.data = data;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEspecialidade() {
		return especialidade;
	}
	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}
	public int getValorConsulta() {
		return valorConsulta;
	}
	public void setValorConsulta(int valorConsulta) {
		this.valorConsulta = valorConsulta;
	}
	
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	
	public void agendarConsulta(String nome, String especialidade, int valorConsulta, String data) {
		System.out.printf("Consulta agendada com  %s na área de %s. Valor a pagar: %d", nome, especialidade, valorConsulta);
	}
}
