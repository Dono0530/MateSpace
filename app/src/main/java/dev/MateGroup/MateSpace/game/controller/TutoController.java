package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import dev.MateGroup.MateSpace.activities.GameActivity;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.game.view.TutoView;
import dev.MateGroup.MateSpace.interfaces.IInputController;

import java.util.List;

public class TutoController implements dev.MateGroup.MateSpace.interfaces.IGameController, dev.MateGroup.MateSpace.interfaces.IViewController, IInputController
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private TutoView         view;
	private GameLogic        gameLogic;
	private boolean          estGameOver;
	private int              etapeTuto;
	private long             tempsEtape;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public TutoController( Context context )
	{
		this.gameLogic   = new GameLogic( (GameActivity) context, this );
		this.view        = new TutoView( context, this );
		this.estGameOver = false;
		this.etapeTuto   = 0;
		this.tempsEtape  = System.currentTimeMillis();
		this.gameBoucle();
	}

	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public TutoView         getView          () { return this.view;                              }
	public List<Enemy     > getLstEnemies    () { return this.gameLogic.getLstEnemies    ();     }
	public List<Projectile> getLstProjectiles() { return this.gameLogic.getLstProjectiles();     }
	public Spaceship        getSpaceship     () { return this.gameLogic.getSpaceship     ();     }
	public float            getSpaceshipX    () { return this.gameLogic.getSpaceshipX(); }
	public float            getSpaceshipY    () { return this.gameLogic.getSpaceshipY(); }
	public int              getScreenWidth   () { return this.gameLogic.getScreenWidth();        }
	public int              getScreenHeight  () { return this.gameLogic.getScreenHeight();       }
	public boolean          estGameOver      () { return this.estGameOver;                       }
	public void             setGameOver      ( boolean b ) { this.estGameOver = b;               }
	public int              getScore         () { return this.gameLogic.getScore();              }
	public Context          getContext       () { return this.view.getContext();                 }
	public int              getEtapeTuto     () { return this.etapeTuto;                         }

	/*╔════════════════════════╗*/
	/*║   Méthodes             ║*/
	/*╚════════════════════════╝*/
	public void gameBoucle()
	{
		this.gameLogic.startThreads();
	}

	public void bougerSpaceship( float x, float y ) { this.gameLogic.bougerSpaceship(x, y); }
	public void setScreenDimensions(int width, int height) { this.gameLogic.setScreenDimensions(width, height); }

	public void maj               () { this.gameLogic.maj             (); }
	public void majIhm            () { this.view.invalidate       (); }
	public void majModelProjectile() { this.gameLogic.majModelProjectile(); }
	public void majModelEnemies   () { }

	public void avancerEtape()
	{
		this.etapeTuto++;
		this.tempsEtape = System.currentTimeMillis();
	}

	public boolean estEtapeTerminee(long delaiMs)
	{
		return System.currentTimeMillis() - this.tempsEtape >= delaiMs;
	}

	public void stop()
	{
		this.gameLogic.stopThreads();
	}
}
