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

	public boolean possedePoint(float x, float y)
	{
		// Rayon de collision (triangle : base 120 et hauteur 240)
		float shipRadius = 80f;

		float dx       = x - this.posX;
		float dy       = y - this.posY;
		float distance = (float) Math.sqrt(dx * dx + dy * dy);

		return distance < shipRadius;
	}
}
