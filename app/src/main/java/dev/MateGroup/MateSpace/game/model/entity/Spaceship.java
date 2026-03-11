package dev.MateGroup.MateSpace.game.model.entity;

public class Spaceship
{
	/*---------------------------*/
	/* Attributs                 */
	/*---------------------------*/
	// Stat spaceship
	private int pv;

	// Positon
	private int posX;
	private int posY;

	/*---------------------------*/
	/* Constructeurs             */
	/*---------------------------*/
	public Spaceship(int pv, int posY, int posX)
	{
		this.pv   = pv;
		this.posY = posY;
		this.posX = posX;
	}
	public Spaceship()
	{
		this.pv   = 100;
		this.posX = 0;
		this.posY = 0;
	}

	/*---------------------------*/
	/* Accesseurs/Modificateurs  */
	/*---------------------------*/
	public int getPv  () { return this.pv  ; }
	public int getPosY() { return this.posY; }
	public int getPosX() { return this.posX; }

	public void setPv  (int pv  ) { this.pv   = pv  ; }
	public void setPosX(int posX) { this.posX = posX; }
	public void setPosY(int posY) { this.posY = posY; }

}
