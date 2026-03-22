package dev.MateGroup.MateSpace.game.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.MotionEvent;

import dev.MateGroup.MateSpace.game.controller.TurorialController;
import dev.MateGroup.MateSpace.game.view.draw.Draw;
import dev.MateGroup.MateSpace.game.view.input.InputManager;
import dev.MateGroup.MateSpace.interfaces.IControllerForInput;
import dev.MateGroup.MateSpace.interfaces.IControllerForView;

public class View extends android.view.View
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private IControllerForView ctlr;
	private InputManager       inputManager;
	private Draw               draw;
	private boolean            estInitialise;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public View( IControllerForView ctlr, Context context)
	{
		super( context );
		this.ctlr          = ctlr;
		this.draw          = new Draw ( ctlr );
		this.inputManager  = new InputManager( (IControllerForInput) ctlr, context );
		this.estInitialise = false;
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

		this.ctlr.setScreenDimensions(width, height);

		if ( !this.estInitialise )
		{
			this.ctlr.bougerSpaceship( width / 2f, height - 375f );
			this.estInitialise = true;
		}

		if ( this.ctlr instanceof TurorialController )
		{
			TurorialController tutoCtrl = (TurorialController) this.ctlr;
			tutoCtrl.showCurrentStep();
		}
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

		if ( this.ctlr instanceof TurorialController )
		{
			TurorialController tutoCtrl = (TurorialController) this.ctlr;
			if ( ! tutoCtrl.getSquareToDraw().isEmpty() )
			{
				this.draw.drawSquare ( tutoCtrl.getSquareToDraw(), canvas );
				this.draw.drawMessage( tutoCtrl.getCurrentStep (), canvas );
			}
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