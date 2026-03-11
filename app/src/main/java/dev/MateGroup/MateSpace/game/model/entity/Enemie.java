package dev.MateGroup.MateSpace.game.model.entity;

public class Enemie
{
	/*---------------------------*/
	/* Attributs                 */
	/*---------------------------*/
	private int pv;

	// Positon
	private int posX;
	private int posY;

	/*---------------------------*/
	/* Constructeurs             */
	/*---------------------------*/
	public Enemie(int pv, int posY, int posX)
	{
		this.pv   = pv;
		this.posY = posY;
		this.posX = posX;
	}
	public Enemie()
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
