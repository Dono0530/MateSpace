package dev.MateGroup.MateSpace.game.view.draw;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;

public class Draw
{
	/*╔════════════════════════╗*/
	/*║      Constantes        ║*/
	/*╚════════════════════════╝*/
	private static final int   COLOR_PROJECTILE = Color.YELLOW;
	private static final int   COLOR_ENEMY      = Color.RED;
	private static final int   COLOR_SPACESHIP  = Color.BLUE;
	private static final float SIZE_SPACESHIP   = 120f;
	private static final float SIZE_PROJECTILE  = 10f;



	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private GameController ctrl;
	private Paint          paint;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public Draw(GameController ctrl)
	{
		this.ctrl  = ctrl;
		this.paint = new Paint();
	}

	/*╔════════════════════════╗*/
	/*║    Méthodes dessins    ║*/
	/*╚════════════════════════╝*/
	public void drawProjectiles( Canvas canvas )
	{
		this.paint.setColor(Color.YELLOW    );
		this.paint.setStyle(Paint.Style.FILL);

		float posX, posY;
		for ( Projectile p : this.ctrl.getLstProjectiles() )
		{
			posY = p.getPosY();
			posX = p.getPosX();

			canvas.drawCircle(posX, posY, Draw.SIZE_PROJECTILE, this.paint);
		}
	}

	public void drawEnemies( Canvas canvas )
	{
		this.paint.setColor(Color.RED);

		for ( Enemie e : this.ctrl.getLstEnemies () )
		{
			canvas.drawPath(e.getPath(), this.paint);
		}
	}

	public void drawSpaceship( Canvas canvas)
	{
		paint.setColor (Color.BLUE);
		float sx   = this.ctrl.getSpaceship().getPosX();
		float sy   = this.ctrl.getSpaceship().getPosY();
		float size = 120f;
		Path ship = new Path();
		ship.moveTo(sx, sy - size);                // pointe haute
		ship.lineTo(sx - size / 2f, sy + size); // bas gauche
		ship.lineTo(sx + size / 2f, sy + size); // bas droite
		ship.close();
		canvas.drawPath(ship, paint);

		// Réacteur du vaisseau (cercle orange)
		paint.setColor(Color.parseColor("#FF6600"));
		canvas.drawCircle(sx, sy + size, 12f, paint);
	}

}
