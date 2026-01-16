import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to Blacksword! Enter the hero's name:");
		
		Heroi heroi = new Heroi(sc.nextLine());
		Inimigo inimigo = new Inimigo("Sawren");
		
		
		while(heroi.estaVivo() && inimigo.estaVivo()) {
			

			
			heroi.escolherAcao(inimigo);
			
			if(!inimigo.estaVivo()) {
				
				break;
			}
			
				
			
				inimigo.jogadaInimiga(heroi);
				
				System.out.println(heroi.nome + " -> HP: " + heroi.vida + " | " + inimigo.nome + " -> HP: " + inimigo.vida);
				System.out.println(heroi.nome + " -> Mana: " + heroi.mana + " | " + inimigo.nome + " -> Mana: " + inimigo.mana);
	            System.out.println("--------------------------------");
			}
		
		if(heroi.estaVivo()) {
            System.out.println("PARABÉNS! VOCÊ VENCEU!");
        } else {
            System.out.println("GAME OVER...");
        }
		
		
		sc.close();
	}			
}			
			
		

