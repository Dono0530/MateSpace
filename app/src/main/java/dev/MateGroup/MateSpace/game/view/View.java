package dev.MateGroup.MateSpace.game.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.game.view.draw.Draw;

public class View extends android.view.View
{
	/*---------------------------*/
	/*         Attributs         */
	/*---------------------------*/
	private GameController ctlr;
	private Draw           draw;

	/*---------------------------*/
	/*       Constructeur        */
	/*---------------------------*/
	public View( Context context, GameController ctlr )
	{
		super(context);
		this.ctlr = ctlr;
		this.draw = new Draw ( ctlr );
	}

	/*---------------------------*/
	/*         Méthodes          */
	/*---------------------------*/
	@Override
	protected void onSizeChanged(int width, int height, int oldw, int oldh)
	{
		super.onSizeChanged(width, height, oldw, oldh);

		this.ctlr.getSpaceship().setPosX(width / 2f);
		this.ctlr.getSpaceship().setPosY(height - 150);
	}

	@Override
	protected void onDraw( Canvas canvas )
	{
		super.onDraw(canvas);
		canvas.drawColor(Color.BLACK);

		this.draw.drawProjectiles( canvas );
		this.draw.Enemies        ( canvas );
		this.draw.drawSpaceship  ( canvas );
	}


}