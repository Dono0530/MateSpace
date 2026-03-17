package dev.MateGroup.MateSpace.game.model.entity;

public class Spaceship
{
	/*---------------------------*/
	/* Attributs                 */
	/*---------------------------*/
	// Stat spaceship
	private int pv;

	// Positon
	private float posX;
	private float posY;

	/*---------------------------*/
	/* Constructeurs             */
	/*---------------------------*/
	public Spaceship(int pv, float posY, float posX)
	{
		this.pv   = pv;
		this.posY = posY;
		this.posX = posX;
	}
	public Spaceship()
	{
		this.pv   = 100;
		this.posX = 500;
		this.posY = 500;
	}

	/*---------------------------*/
	/* Accesseurs/Modificateurs  */
	/*---------------------------*/
	public synchronized int   getPv  () { return this.pv  ; }
	public synchronized float getPosY() { return this.posY; }
	public synchronized float getPosX() { return this.posX; }

	public synchronized void setPv   (int pv    ) { this.pv   = pv  ; }
	public synchronized void setPosX(float posX) { this.posX = posX; }
	public synchronized void setPosY(float posY) { this.posY = posY; }


	public boolean possede(float x, float y)
	{
		return true;
	}
}
