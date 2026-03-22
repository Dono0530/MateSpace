package dev.MateGroup.MateSpace.game.view.draw;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

import dev.MateGroup.MateSpace.Saves.Save;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.interfaces.IControllerForView;

public class Draw
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private IControllerForView ctrl;
	private Paint              paint;
	private boolean            scoreSauvegarde;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public Draw(IControllerForView ctrl)
	{
		this.ctrl            = ctrl;
		this.paint           = new Paint();
		this.scoreSauvegarde = false;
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
		this.scoreSauvegarde = false;

		paint.setTypeface(Typeface.create(Typeface.MONOSPACE, Typeface.BOLD));
		paint.setTextSize(this.ctrl.getScreenWidth() * 0.07f);
		paint.setColor(0xFF00FF44);
		paint.setAntiAlias(true);

		canvas.drawText( String.valueOf(this.ctrl.getScore()),
		                 this.ctrl.getScreenWidth () * 0.04f,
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


		String score = this.ctrl.getContext().getString( dev.MateGroup.MateSpace.R.string.score ) + " " + this.ctrl.getScore();
		textWidth    = this.paint.measureText(score);
		x            = (float) this.ctrl.getScreenWidth () / 2f - textWidth / 2f;
		y            = (float) this.ctrl.getScreenHeight() / 2f + 100f;
		canvas.drawText(score, x, y, this.paint);

		if ( !this.scoreSauvegarde )
		{
			Save.saveScore( this.ctrl.getContext(), this.ctrl.getScore() );
			this.scoreSauvegarde = true;
		}
	}

	public void drawSquare(Path squareToDraw, Canvas canvas)
	{
		this.paint.setColor(Color.YELLOW);
		this.paint.setStrokeWidth(8f);
		canvas.drawPath(squareToDraw, this.paint);
		this.paint.setStyle(Paint.Style.FILL);
	}

	public void drawMessage(int currentStep, Canvas canvas)
	{
		String message;
		switch (currentStep)
		{
			case  1 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step1 ); break;}
			case  2 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step2 ); break;}
			case  3 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step3 ); break;}
			case  4 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step4 ); break;}
			case  5 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step5 ); break;}
			case  6 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step6 ); break;}
			case  7 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step7 ); break;}
			case  8 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step8 ); break;}
			case  9 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step9 ); break;}
			case 10 : {message = this.ctrl.getContext().getString(dev.MateGroup.MateSpace.R.string.step10); break;}
			default : { return; }
		}

		TextPaint textPaint = new TextPaint(this.paint);
		textPaint.setColor(Color.WHITE);
		textPaint.setTypeface(Typeface.create(Typeface.MONOSPACE, Typeface.BOLD));
		textPaint.setTextSize(Math.max(32f, this.ctrl.getScreenWidth() * 0.055f));
		textPaint.setAntiAlias(true);

		int          largeurMax = (int) (this.ctrl.getScreenWidth() * 0.85f);
		StaticLayout layout     = StaticLayout.Builder.obtain(message, 0, message.length(), textPaint, largeurMax)
			.setAlignment(Layout.Alignment.ALIGN_CENTER)
			.setLineSpacing(0f, 1.15f)
			.setIncludePad(false)
			.build();

		float x = (this.ctrl.getScreenWidth() - layout.getWidth()) / 2f;
		float y = (this.ctrl.getScreenHeight() - layout.getHeight()) / 2f;

		canvas.save();
		canvas.translate(x, y);
		layout.draw(canvas);
		canvas.restore();
	}
}
