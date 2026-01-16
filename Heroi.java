import java.util.Scanner;

public class Heroi extends Personagem {

	Heroi(String nome){
		super(nome);
	}
	
	Scanner sc = new Scanner(System.in);
	

	
	void escolherAcao(Personagem inimigo){
		
		this.defesa = false;
		char escolha;
		boolean turnoValido = false;
	
	do { 	
		
		System.out.println("---Your turn---");
		System.out.println("What will you do?");		
		System.out.println("A - Attack   | M - Magic Attack |  D - Defense");	
		escolha = Character.toUpperCase(sc.next().charAt(0));
		
		switch(escolha) {
		
		case 'A':

			ataque(inimigo);
			turnoValido = true;
			break;
			
		case 'M':

			if(ataqueMagico(inimigo) == true) {
				turnoValido = true;
				
			}else {
				
				System.out.println("Tente Atacar com espada ou Defender)!");
			}
		
			break;
	
			
		case 'D':

		
			defender();
			turnoValido = true;
			break;
			
		default:
			System.out.println("Invalid option, try again!"); //nao muda a variavel booleana que faz sair do loop
			
			System.out.println("---Your turn---");
			System.out.println("What will you do?");		
			System.out.println("A - Attack   | M - Magic Attack |  D - Defense");
		}
		

	}

			while(turnoValido == false);
			
		
		
	}
	
}
