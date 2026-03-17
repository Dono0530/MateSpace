package dev.MateGroup.MateSpace.game.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;
import dev.MateGroup.MateSpace.game.view.draw.Draw;

public class View extends android.view.View
{
	/*---------------------------*/
	/*         Attributs         */
	/*---------------------------*/
	private GameController ctlr;
	private Draw draw;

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
	protected void onDraw( Canvas canvas )
	{
		super.onDraw(canvas);
		canvas.drawColor(Color.BLACK);

		this.draw.drawProjectiles( canvas );
		this.draw.Enemies        ( canvas );
		this.draw.drawSpaceship  ( canvas );
	}


}