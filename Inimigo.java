import java.util.Random;
		
		
public class Inimigo extends Personagem {

	Random gerador = new Random();
	Inimigo(String nome) {
		super(nome);
	
	}

	
	
	void jogadaInimiga(Personagem inimigoHeroi){
		
		System.out.println("---Enemy's turn---");

		this.defesa = false; //remove a defesa para que ele nao ataque com a defesa ativa
		int escolha; // 0, 1 ou 2
		boolean turnoValido = false; //quando for verdadeiro, significa que nao precisa mais continuar no turno.
	
do {
	escolha = gerador.nextInt(3);

		switch (escolha) {
	
		    case 0: 
		    ataque(inimigoHeroi);
		    turnoValido = true;
		    break;
		    
		    case 1:
		  
		    if(ataqueMagico(inimigoHeroi)==true) { // se o ataque magico deu certo (possuia mana)
		    	turnoValido = true;
		    }
		    
		    break;
		    
		    case 2:
		    	
		    	defender();
		    	turnoValido = true;
		    	break;
		}

		//como ele nunca vai errar nas opções, não precisa do default
		
}while(turnoValido == false); //continua sendo falso caso o ataque magico do inimigo nao funcione devido a falta de mana

	}
}
