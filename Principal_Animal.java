package ClasseAbstrata;

public class Principal_Animal {

	public static void main(String[] args) {
		
		Lobo lobo = new Lobo("Zé do Uivo", "Macho", "Aquela lá");
		lobo.emitirSom();
		
		System.out.println("-----------------------");
		
		Leao leao = new Leao("Leoncia", "Fêmea", "Aquela lá");
		leao.emitirSom();
		
		System.out.println("-----------------------");
		
		Tigre tigre = new Tigre("Triguesa", "Fêmea", "Aquela lá");
		tigre.emitirSom();
		
		System.out.println("-----------------------");
		
		Cachorro cachorro = new Cachorro("João Latidão", "Macho", "Aquela lá");
		cachorro.emitirSom();
		
		System.out.println("-----------------------");
		
		Gato gato = new Gato("Chimbinha", "Macho", "Aquela lá");
		gato.emitirSom();
		
	}
}