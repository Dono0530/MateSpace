package dev.MateGroup.MateSpace.game.view.draw;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;

public class Draw
{
	/*╔════════════════════════╗*/
	/*║      Constantes        ║*/
	/*╚════════════════════════╝*/
	private static final int   COLOR_PROJECTILE = Color.YELLOW;
	private static final int   COLOR_ENEMY      = Color.RED;
	private static final int   COLOR_SPACESHIP  = Color.BLUE;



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
		this.paint.setColor(Draw.COLOR_PROJECTILE);
		this.paint.setStyle(Paint.Style.FILL     );

		for ( Projectile p : this.ctrl.getLstProjectiles () )
		{
			canvas.drawPath(p.getPath(), this.paint);
		}
	}

	public void drawEnemies( Canvas canvas )
	{
		this.paint.setColor(Draw.COLOR_ENEMY);

		for ( Enemy e : this.ctrl.getLstEnemies () )
		{
			canvas.drawPath(e.getPath(), this.paint);
		}
	}

	public void drawSpaceship( Canvas canvas)
	{
		paint.setColor (Draw.COLOR_SPACESHIP);
		canvas.drawPath(this.ctrl.getSpaceship().getPath(), this.paint);
	}

}
