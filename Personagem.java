import java.util.Random;

public class Personagem {
	
	Random gerador = new Random();
	
	protected String nome;
	protected int vida;
	protected int mana;
	protected boolean defesa;
	
	Personagem (String nome) { //construtor da classe
		
		this.nome = nome;
		this.vida = 100;
		this.mana = 50;
		this.defesa = false;
		
	}
	
	void ataque(Personagem x) {
		
		int dano = gerador.nextInt(11) + 5; //gera um dano de 0 a 10 + 5
		x.receberDano(dano,this,"espadada"); //o personagem recebido nessa função ira receber o dano. o this passado é o objeto que chamou a função ataque

	}
	
	boolean ataqueMagico(Personagem x) {
		
		if(mana >= 10) {
		mana -= 10;
		int dano = gerador.nextInt(11) + 10; //gera um dano de 0 a 10 + 10
		
		x.receberDano(dano,this,"bola de fogo hipersonica"); //passa a quantidade de dano e o proprio objeto que esta causando o ataque em x
		return true;
		}else {
			
			System.out.println(nome + " não possui mana!");
			return false;
		}
		
	}
	
	void defender() {
		
		defesa = true;
		System.out.println(this.nome + " defendeu!");
		
	}
	
	void receberDano(int dano, Personagem atacante, String nomeAtaque) {
		
		
		if (this.defesa == true) { //se a defesa da vitima estiver ativa o dano causado é reduzido pela metade


		    dano = dano / 2;  
		    System.out.println(this.nome + " defende e amortece a " + nomeAtaque + " de "+ atacante.nome + " pela metade! " +this.nome +" recebe apenas " + dano + " de dano");

		    //o escudo quebra
		    this.defesa = false; 
	
		}else {
			
			System.out.println(atacante.nome + " atacou " + this.nome + " com " + nomeAtaque + " e causou " + dano + " de dano!"); 
			
		}
		
		vida -= dano; //atualizando a vida do personagem
		
		
		if (vida<0) { //verificação para não ficar negativa
			vida = 0;
		}
		
		
	}
	
	
	public boolean estaVivo() {
		
		if(vida>0) {
			return true;
			
		}else {
			return false;
		}
		
	}
	
	
}
