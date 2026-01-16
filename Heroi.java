import java.util.Scanner;

public class Heroi extends Personagem {

	Heroi(String nome){
		super(nome);
	}
	
	Scanner sc = new Scanner(System.in);
	

	
	void escolherAcao(Personagem inimigo){ //recebe o objeto personagem inimigo
		
		this.defesa = false; //remove a defesa para nao atacar com a defesa ativa
		char escolha;
		boolean turnoValido = false; //mesma logica do inimigo
	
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
			System.out.println("Invalid option, try again!"); //a variavel booleana do loop continua falsa para que entre novamente no loop caso caia no default (letra errada digitada)
			
			System.out.println("---Your turn---"); 
			System.out.println("What will you do?");		
			System.out.println("A - Attack   | M - Magic Attack |  D - Defense");
		}
		

	}

			while(turnoValido == false); 
			
		
		
	}
	
}
