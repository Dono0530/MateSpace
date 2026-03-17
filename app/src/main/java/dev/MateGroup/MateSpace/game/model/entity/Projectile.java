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
	public Projectile(float posX, float posY)
	{
		this.degat = 15;
		this.posX  = posX;
		this.posY  = posY;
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
	public synchronized int getDeagt() {return this.degat;}
	public synchronized float getPosY () {return this.posY; }
	public synchronized float getPosX () {return this.posX; }

	public synchronized void setDegat(int degat) {this.degat = degat;}
	public synchronized void setPosX (float posX ) {this.posX = posX;  }
	public synchronized void setPosY (float posY ) {this.posY = posY;  }
}