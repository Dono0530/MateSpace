package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

public class GameController extends BaseController
{
	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public GameController( Context  context )
	{
		super( context );
		super.gameBoucle();
	}

}
