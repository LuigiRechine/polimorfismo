package polimorfismo;

public class Principal {

	public static void main(String[] args) {
		Lobo lobo = new Lobo("Thor","M","QUalquer");
		lobo.emitirSom();
		
		Leao leao = new Leao("Thor","M","QUalquer");
		leao.emitirSom();
		
		Tigre tigre = new Tigre("Thor","M","QUalquer");
		tigre.emitirSom();
		
		Cachorro cachorro = new Cachorro("Thor","M","QUalquer");
		cachorro.emitirSom();
		
		Gato gato = new Gato("Thor","M","QUalquer");
		gato.emitirSom();
	}

}
