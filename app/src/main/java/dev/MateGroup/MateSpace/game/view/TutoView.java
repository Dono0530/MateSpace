package dev.MateGroup.MateSpace.game.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;

import dev.MateGroup.MateSpace.interfaces.IViewController;
import dev.MateGroup.MateSpace.game.controller.TutoController;
import dev.MateGroup.MateSpace.game.view.draw.Draw;
import dev.MateGroup.MateSpace.game.view.input.InputManager;

public class TutoView extends android.view.View
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private TutoController ctlr;
	private InputManager   inputManager;
	private Draw           draw;
	private Paint          paintTexte;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public TutoView( Context context, TutoController ctlr )
	{
		super(context);
		this.ctlr         = ctlr;
		this.draw         = new Draw( (IViewController) ctlr );
		this.inputManager = new InputManager( ctlr, context );
		this.paintTexte   = new Paint();
		this.paintTexte.setColor( Color.WHITE );
		this.paintTexte.setTextSize( 50 );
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

		afficherEtapeTuto( canvas );
	}

	private void afficherEtapeTuto( Canvas canvas )
	{
		String texte = "";

		switch ( this.ctlr.getEtapeTuto() )
		{
			case 0:
				texte = "Bienvenue au tutoriel !";
				if ( this.ctlr.estEtapeTerminee(3000) ) this.ctlr.avancerEtape();
				break;
			case 1:
				texte = "Touchez l'écran pour déplacer le vaisseau";
				break;
			case 2:
				texte = "Évitez les ennemis !";
				if ( this.ctlr.estEtapeTerminee(3000) ) this.ctlr.avancerEtape();
				break;
			case 3:
				texte = "Bonne chance !";
				if ( this.ctlr.estEtapeTerminee(2000) ) this.ctlr.avancerEtape();
				break;
		}

		if ( !texte.isEmpty() )
		{
			canvas.drawText( texte, 50, 100, this.paintTexte );
		}
	}

	@Override
	public boolean onTouchEvent( MotionEvent event )
	{
		float x = event.getX();
		float y = event.getY();

		switch ( event.getAction() )
		{
			case MotionEvent.ACTION_DOWN   : {this.inputManager.onTouchDown (x, y); this.ctlr.avancerEtape(); break;}
			case MotionEvent.ACTION_MOVE   : {this.inputManager.onTouchMove (x, y); break;}
			case MotionEvent.ACTION_UP     : {                                      break;}
			case MotionEvent.ACTION_CANCEL : {                                      break;}
		}

		return true;
	}
}
