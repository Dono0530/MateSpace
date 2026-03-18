package dev.MateGroup.MateSpace.game.view.draw;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;

public class Draw
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*///E
	private GameController ctrl;
	private Paint          paint;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public Draw(GameController ctrl)
	{
		this.ctrl    = ctrl;
		this.paint   = new Paint();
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
		this.paint.setColor(this.ctrl.getSpaceship().getColor());
		canvas.drawPath(this.ctrl.getSpaceship().getPath(), this.paint);
	}

	public void drawScore(Canvas canvas)
	{
		Paint paint = new Paint();
		paint.setTypeface(Typeface.create(Typeface.MONOSPACE, Typeface.BOLD));
		paint.setTextSize(this.ctrl.getScreenWidth() * 0.07f);
		paint.setColor(0xFF00FF44);
		paint.setAntiAlias(true);

		canvas.drawText((this.ctrl.getScore()+""),
			this.ctrl.getScreenWidth()  * 0.04f,
			this.ctrl.getScreenHeight() * 0.10f,
			paint
		);
	}

	public void drawGameOver( Canvas canvas )
	{
		this.paint.setColor(Color.WHITE);
		this.paint.setTextSize(100f);

		String gameOver  = this.ctrl.getContext().getString( dev.MateGroup.MateSpace.R.string.gameOver );
		float  textWidth = this.paint.measureText(gameOver);
		float  x         = (float) this.ctrl.getScreenWidth () / 2f - textWidth / 2f;
		float  y         = (float) this.ctrl.getScreenHeight() / 2f;
		canvas.drawText(gameOver, x, y, this.paint);
	}
}
