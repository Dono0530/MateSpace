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
		for ( Projectile p : this.ctrl.getLstProjectiles () )
		{
			this.paint.setColor(p.getColor ());
			canvas.drawPath(p.getPath(), this.paint);
		}
	}

	public void drawEnemies( Canvas canvas )
	{
		for ( Enemy e : this.ctrl.getLstEnemies() )
		{
			this.paint.setColor(e.getColor());
			canvas.drawPath(e.getPath(), this.paint);
		}
	}

	public void drawSpaceship( Canvas canvas)
	{
		paint.setColor(this.ctrl.getSpaceship().getColor());
		canvas.drawPath(this.ctrl.getSpaceship().getPath(), this.paint);
	}
}
