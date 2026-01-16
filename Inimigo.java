import java.util.Random;
		
		
public class Inimigo extends Personagem {

	Random gerador = new Random();
	Inimigo(String nome) {
		super(nome);
	
	}

	
	
	void jogadaInimiga(Personagem inimigoHeroi){
		
		System.out.println("---Enemy's turn---");

		this.defesa = false;
		int escolha; // 0, 1 ou 2
		boolean turnoValido = false;
	
do {
	escolha = gerador.nextInt(3);

		switch (escolha) {
	
		    case 0: 
		    ataque(inimigoHeroi);
		    turnoValido = true;
		    break;
		    
		    case 1:
		  
		    if(ataqueMagico(inimigoHeroi)==true) {
		    	turnoValido = true;
		    }
		    
		    break;
		    
		    case 2:
		    	
		    	defender();
		    	turnoValido = true;
		    	break;
		}

}while(turnoValido == false);

	}
}
