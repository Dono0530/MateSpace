package dev.MateGroup.MateSpace.game.model.entity;

public class Projectile
{
	/*---------------------------*/
	/* Attributs                 */
	/*---------------------------*/
	private int degat;

	// Positon
	private float posX;
	private float posY;

	/*---------------------------*/
	/* Constructeurs             */
	/*---------------------------*/
	public Projectile(int pv, float posY, float posX)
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
	public float getPosY () {return this.posY; }
	public float getPosX () {return this.posX; }

	public void setDegat(int degat) {this.degat = degat;}
	public void setPosX (float posX ) {this.posX = posX;  }
	public void setPosY (float posY ) {this.posY = posY;  }
}