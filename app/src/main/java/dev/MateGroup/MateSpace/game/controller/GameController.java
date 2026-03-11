package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;
import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.view.View;

public class GameController
{
	/*╔════════════════════════╗*/
	/*║       Attribut         ║*/
	/*╚════════════════════════╝*/
	private View  view;
	private Model model;

	private float w;
	private float h;

	/*╔════════════════════════╗*/
	/*║     Controlleur        ║*/
	/*╚════════════════════════╝*/
	public GameController( Context context,float w, float h )
	{
		this.w = w;
		this.h = h;


		this.model = new Model( );
		this.view  = new View( context , this );
	}

	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public float getH()
	{
		return h;
	}

	public View getView()
	{
		return view;
	}

	public float getW()
	{
		return w;
	}

}
