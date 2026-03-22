package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Region;

import java.util.ArrayList;
import java.util.List;

import dev.MateGroup.MateSpace.activities.TutorialActivity;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.enemy.EnemyType;

public class TurorialController extends BaseController
{
	/*╔════════════════════════╗*/
	/*║  Attributs             ║*/
	/*╚════════════════════════╝*/
	private final int TOTAL_STEP;
	private int  currentStep;
	private Path squareToDraw;

	/*╔════════════════════════╗*/
	/*║  Constructeur          ║*/
	/*╚════════════════════════╝*/
	public TurorialController( Context context)
	{
		super(context);
				
		/**
		 * Nombre d'étapes :
		 *  - Déplacement :
		 *     - 1 : Déplacement vers la droite
		 *     - 2 : Déplacement vers la gauche
		 *
		 *  - Tir :
		 *     - 3 : Tir
		 *
		 *  - Adversaires :
		 *     - 4 : Adversaire basique
		 *     - 5 : Différents adversaire
		 *
		 *  - Score :
		 *     - 6 : Score
		 *
		 *  - Fin :
		 *     - 7 : Fin
 		 */
		this.TOTAL_STEP   = 8;
		this.currentStep  = 1;
		this.squareToDraw = new Path();

		this.showCurrentStep();
	}

	/*╔════════════════════════╗*/
	/*║  Getters/Setters       ║*/
	/*╚════════════════════════╝*/
	public int     getCurrentStep () { return this.currentStep;                    }
	public Path    getSquareToDraw() { return this.squareToDraw;                   }

	private void nextStep()
	{
		this.setCurrentStep(this.currentStep + 1);
		this.showCurrentStep();
	}

	public void showCurrentStep()
	{
		this.squareToDraw = new Path();

		switch (this.currentStep)
		{
			case  1 : {this.showStep1 (); break;}
			case  2 : {this.showStep2 (); break;}
			case  3 : {this.showStep3 (); break;}
			case  4 : {this.showStep4 (); break;}
			case  5 : {this.showStep5 (); break;}
			case  6 : {this.showStep6 (); break;}
			case  7 : {this.showStep7 (); break;}
			case  8 : {this.showStep8 (); break;}
			case  9 : {this.showStep9 (); break;}
			case 10 : {this.showStep10(); break;}
		}
	}

	private void setCurrentStep(int step) { this.currentStep = step; }

	private boolean estDansCarree() 
	{
		Region region = new Region();
		region.setPath( this.squareToDraw, new Region(0, 0, super.getScreenWidth(), super.getScreenHeight()));

		return region.contains((int) super.getSpaceshipX(), (int) super.getSpaceshipY());
	}
	
	/*╔════════════════════════╗*/
	/*║  Etapes                ║*/
	/*╚════════════════════════╝*/
	private void showStep1()
	{
		this.squareToDraw = new Path();
		float left        = 50;
		float right       = super.getSpaceship ().getSize() + 100 + left;
		float top         = super.getSpaceshipY()           - 150;
		float bottom      = super.getSpaceshipY()           + 150;

		squareToDraw.addRect( left, top, right, bottom, Path.Direction.CW);
	}

	private void showStep2()
	{
		this.squareToDraw = new Path();
		float left        = super.getScreenWidth()           - 400;
		float right       = super.getSpaceship  ().getSize() + 100 + left;
		float top         = super.getSpaceshipY ()           - 150;
		float bottom      = super.getSpaceshipY ()           + 150;

		squareToDraw.addRect( left, top, right, bottom, Path.Direction.CW);
	}

	private void showStep3()
	{
		super.THREAD_PROJECTILE.start();
		super.THREAD_MOUVEMENT .start();

		this.waitAndSkeepStep( 1000 );
	}

	private void showStep4()
	{
		super.majModelEnemies();

		this.squareToDraw = new Path();
		float left        = super.getLstEnemies().get(0).getPosX() - 50;
		float right       = super.getLstEnemies().get(0).getSize() + 100 + left;
		float top         = super.getSpaceshipY()                  - 150;
		float bottom      = super.getSpaceshipY()                  + 150;

		squareToDraw.addRect( left, top, right, bottom, Path.Direction.CW);
	}

	private void showStep5()
	{
		super.THREAD_PROJECTILE.interrupt();
		super.THREAD_MOUVEMENT .interrupt();

		this.getLstProjectiles().clear();

		super.getLstEnemies().add( new Enemy(30, 15, 400f, super.getScreenWidth() / 2 ) );
		this.waitAndSkeepStep( 2500 );
	}

	private void showStep6()
	{
		super.getLstEnemies().clear();
		super.getLstEnemies().add( new Enemy(40, 20, 400f, super.getScreenWidth() / 2, 60, EnemyType.ASTEROIDE  , Color.MAGENTA));
		this.waitAndSkeepStep( 2500 );
	}

	private void showStep7()
	{
		super.getLstEnemies().clear();
		super.getLstEnemies().add( new Enemy(45, 40, 400f, super.getScreenWidth() / 2, 70, EnemyType.SPACESHIP_1, Color.GRAY ) );
		this.waitAndSkeepStep( 2500 );
	}

	private void showStep8()
	{
		super.getLstEnemies().clear();
		super.getLstEnemies().add( new Enemy(50, 50, 400f, super.getScreenWidth() / 2, 90, EnemyType.SPACESHIP_1, Color.LTGRAY ) );
		this.waitAndSkeepStep( 2500 );
	}

	private void showStep9()
	{
		super.getLstEnemies().clear();
		super.getLstEnemies().add( new Enemy(60, 60, 400f, super.getScreenWidth() / 2, 110, EnemyType.SPACESHIP_1, Color.DKGRAY ) );
		this.waitAndSkeepStep( 2500 );
	}

	private void showStep10()
	{
		super.getLstEnemies().clear();
		this.waitAndSkeepStep( 2500 );

		TutorialActivity act = (TutorialActivity) super.getContext();
		act.stopTuto();
	}

	private void waitAndSkeepStep( long timeToWait )
	{
		new Thread(() ->
		{
			try
			{
				Thread.sleep(timeToWait);
				this.nextStep();
			} catch (InterruptedException e) { throw new RuntimeException(e); }
		}).start();
	}


	/*╔════════════════════════╗*/
	/*║  Override              ║*/
	/*╚════════════════════════╝*/
	@Override
	public void majView()
	{
		if ( this.currentStep <  3 && this.estDansCarree ()           ) { this.nextStep(); }
		if ( this.currentStep == 4 && super.getLstEnemies().isEmpty() ) { this.nextStep(); }

		super.majView();
	}
}
