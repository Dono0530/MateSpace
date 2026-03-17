package dev.MateGroup.MateSpace.game.view.input;

import dev.MateGroup.MateSpace.game.controller.GameController;

public class InputManager
{

	/*╔════════════════════════╗*/
	/*║       Attribut         ║*/
	/*╚════════════════════════╝*/
	private GameController ctlr;

	private float posX;
	private float posY;

	/*╔════════════════════════╗*/
	/*║     Controlleur        ║*/
	/*╚════════════════════════╝*/
	public InputManager( GameController ctlr )
	{
		this.ctlr = ctlr;
		this.posX = 0;
		this.posY = 0;
	}

	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/

	public float getPosX() { return posX; }
	public float getPosY() { return posY; }

	/*╔════════════════════════╗*/
	/*║        Méthodes        ║*/
	/*╚════════════════════════╝*/

	public boolean updatePosition( float x, float y )
	{
		this.posX = x;
		this.posY = y;
		this.ctlr.bougerSpaceship(x, 100);
		return true;
	}

}
