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
	public int   getPv  () { return this.pv  ; }
	public float getPosY() { return this.posY; }
	public float getPosX() { return this.posX; }

	public void setPv   (int pv    ) { this.pv   = pv  ; }
	public void setPosX(float posX) { this.posX = posX; }
	public void setPosY(float posY) { this.posY = posY; }


	public boolean possede(float x, float y)
	{
		return true;
	}
}
