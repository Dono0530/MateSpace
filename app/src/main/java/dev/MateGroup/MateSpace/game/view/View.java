package dev.MateGroup.MateSpace.game.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;

import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;

public class View extends android.view.View
{
	/*---------------------------*/
	/*         Attributs         */
	/*---------------------------*/
	private Paint paint;
	private Model model;

	/*---------------------------*/
	/*       Constructeur        */
	/*---------------------------*/
	public View( Context context, Model model )
	{
		super(context);
		this.model = model;
		this.paint = new Paint();
		paint.setAntiAlias(true);
	}

	/*---------------------------*/
	/*         Méthodes          */
	/*---------------------------*/
	@Override
	protected void onDraw( Canvas canvas )
	{
		super.onDraw(canvas);

		// --- Fond : espace noir ---
		canvas.drawColor(Color.BLACK);

		// --- Projectiles (rectangles jaunes) ---
		paint.setColor(Color.YELLOW);
		paint.setStyle(Paint.Style.FILL);
		for ( Projectile p : model.getLstProjectiles() )
		{
			canvas.drawRect(p.getPosX() - 5, p.getPosY() - 20, p.getPosX() + 5, p.getPosY(), paint);
		}

		// --- Ennemis (losanges rouges) ---
		paint.setColor(Color.RED);
		for ( Enemie e : model.getLstEnemies() )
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

		// --- Vaisseau joueur (triangle cyan) ---
		paint.setColor(Color.CYAN);
		float sx   = model.getSpaceship().getPosX();
		float sy   = model.getSpaceship().getPosY();
		float size = 60f;
		Path  ship = new Path();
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