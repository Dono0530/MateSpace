package dev.MateGroup.MateSpace.game.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.MotionEvent;

import dev.MateGroup.MateSpace.interfaces.IInputController;
import dev.MateGroup.MateSpace.interfaces.IViewController;
import dev.MateGroup.MateSpace.game.view.draw.Draw;
import dev.MateGroup.MateSpace.game.view.input.InputManager;

public class View extends android.view.View
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private IViewController ctlr;
	private InputManager   inputManager;
	private Draw           draw;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public View( Context context, IViewController ctlr )
	{
		super(context);
		this.ctlr         = ctlr;
		this.draw         = new Draw ( ctlr );
		this.inputManager = new InputManager( (IInputController) ctlr, context );
	}

	/*╔════════════════════════╗*/
	/*║      Accesseurs        ║*/
	/*╚════════════════════════╝*/
	public InputManager getInputManager() { return this.inputManager; }

	/*╔════════════════════════╗*/
	/*║    Méthodes Override   ║*/
	/*╚════════════════════════╝*/
	@Override
	protected void onSizeChanged(int width, int height, int oldw, int oldh)
	{
		super.onSizeChanged(width, height, oldw, oldh);

		this.ctlr.setScreenDimensions   (width, height);
		this.ctlr.getSpaceship().setPosX(width /    2f);
		this.ctlr.getSpaceship().setPosY(height - 375f);
	}

	@Override
	protected void onDraw( Canvas canvas )
	{
		super.onDraw(canvas);
		canvas.drawColor(Color.BLACK);

		if ( this.ctlr.estGameOver() )
		{
			this.draw.drawGameOver(canvas);
			return;
		}

		this.draw.drawProjectiles( canvas );
		this.draw.drawEnemies    ( canvas );
		this.draw.drawSpaceship  ( canvas );
		this.draw.drawScore      ( canvas );
	}

	@Override
	public boolean onTouchEvent( MotionEvent event )
	{
		float x = event.getX();
		float y = event.getY();

		switch ( event.getAction() )
		{
			case MotionEvent.ACTION_DOWN   : {this.inputManager.onTouchDown (x, y); break;}
			case MotionEvent.ACTION_MOVE   : {this.inputManager.onTouchMove (x, y); break;}
			case MotionEvent.ACTION_UP     : {                                      break;}
			case MotionEvent.ACTION_CANCEL : {                                      break;}
		}

		return true;
	}
}