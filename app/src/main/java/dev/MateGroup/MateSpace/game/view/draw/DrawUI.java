package dev.MateGroup.MateSpace.game.view.draw;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

import dev.MateGroup.MateSpace.game.controller.GameController;

public class DrawUI
{
	/*╔════════════════════════╗*/
	/*║      Constantes        ║*/
	/*╚════════════════════════╝*/
	private static final int   COLOR_TEXT        = Color.WHITE;
	private static final float TEXT_SIZE_NORMAL  = 40f;
	private static final float TEXT_SIZE_TITLE   = 60f;
	private static final float PADDING           = 100f;

	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private GameController ctrl;
	private Paint          paint;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public DrawUI( GameController ctrl )
	{
		this.ctrl  = ctrl;
		this.paint = new Paint();
		this.paint.setColor( DrawUI.COLOR_TEXT );
		this.paint.setAntiAlias( true );
	}

	/*╔════════════════════════╗*/
	/*║    Méthodes dessins    ║*/
	/*╚════════════════════════╝*/

	public void drawGameUI( Canvas canvas )
	{
		this.drawScore  ( canvas );
		this.drawMessage( canvas );
	}

	private void drawScore( Canvas canvas )
	{
		this.paint.setTextSize( DrawUI.TEXT_SIZE_NORMAL );
		this.paint.setColor( DrawUI.COLOR_TEXT );
		String scoreText = "Score: " + this.ctrl.getGameUI().getScore();

		// bas gauche
		float x = DrawUI.PADDING;
		float y = this.ctrl.getScreenHeight() - DrawUI.PADDING;

		canvas.drawText( scoreText, x, y, this.paint );
	}
	private void drawMessage( Canvas canvas )
	{
		if ( !this.ctrl.getGameUI().estAfficherMessage() ) { return; }

		this.paint.setTextSize( DrawUI.TEXT_SIZE_TITLE );
		String message = this.ctrl.getGameUI().getMessage();

		// centrer
		float textWidth = this.paint.measureText( message );
		float x = (this.ctrl.getScreenWidth() - textWidth) / 2f;
		float y = this.ctrl.getScreenHeight() / 2f;

		canvas.drawText( message, x, y, this.paint );
	}

	public void drawCustomText( Canvas canvas, String text, float x, float y, float textSize, int color )
	{
		this.paint.setTextSize( textSize );
		this.paint.setColor( color );
		canvas.drawText( text, x, y, this.paint );
		this.paint.setColor( DrawUI.COLOR_TEXT ); // Réinitialiser la couleur
	}
}
