package dev.MateGroup.MateSpace.game.model.entity;

public class Projectile
{
	/*---------------------------*/
	/* Attributs                 */
	/*---------------------------*/
	private int degat;

	// Positon
	private int posX;
	private int posY;

	/*---------------------------*/
	/* Constructeurs             */
	/*---------------------------*/
	public Projectile(int pv, int posY, int posX)
	{
		this.degat = pv;
		this.posY  = posY;
		this.posX  = posX;
	}

	public Projectile()
	{
		this.degat = 10;
		this.posX  = 0;
		this.posY  = 0;
	}

	/*---------------------------*/
	/* Accesseurs/Modificateurs  */
	/*---------------------------*/
	public int getDeagt() {return this.degat;}
	public int getPosY () {return this.posY; }
	public int getPosX () {return this.posX; }

	public void setDegat(int degat) {this.degat = degat;}
	public void setPosX (int posX ) {this.posX = posX;  }
	public void setPosY (int posY ) {this.posY = posY;  }
}