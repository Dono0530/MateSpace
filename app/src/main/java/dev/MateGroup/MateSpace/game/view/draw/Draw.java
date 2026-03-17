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
	private GameController ctrl;
	private Paint          paint;

	public Draw(GameController ctrl)
	{
		this.ctrl  = ctrl;
		this.paint = new Paint();
	}

	public void drawProjectiles( Canvas canvas )
	{
		paint.setColor(Color.YELLOW);
		paint.setStyle(Paint.Style.FILL);
		for ( Projectile p : this.ctrl.getLstProjectiles () )
		{
			canvas.drawRect(p.getPosX() - 5, p.getPosY() - 20, p.getPosX() + 5, p.getPosY() + 5, paint);
		}
	}

	public void Enemies( Canvas canvas )
	{
		paint.setColor(Color.RED);
		for ( Enemie e : this.ctrl.getLstEnemies () )
		{
			float ex      = e.getPosX();
			float ey      = e.getPosY();
			float r       = 40f;
			Path  diamond = new Path();
			diamond.moveTo(ex, ey - r);      // haut
			diamond.lineTo(ex + r, ey);      // droite
			diamond.lineTo(ex, ey + r);      // bas
			diamond.lineTo(ex - r, ey);      // gauche
			diamond.close();
			canvas.drawPath(diamond, paint);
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
