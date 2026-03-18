package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import dev.MateGroup.MateSpace.activities.GameActivity;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.game.view.View;
import dev.MateGroup.MateSpace.interfaces.IInputController;

import java.util.List;

public class GameController implements dev.MateGroup.MateSpace.interfaces.IGameController, dev.MateGroup.MateSpace.interfaces.IViewController, IInputController
{
	/*╔════════════════════════╗*/
	/*║       Attribut         ║*/
	/*╚════════════════════════╝*/
	private View             view;
	private GameLogic        gameLogic;
	private boolean          estGameOver;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public GameController( Context  context )
	{
		this.gameLogic   = new GameLogic( (GameActivity) context, this );
		this.view        = new View( context, this );
		this.estGameOver = false;
		this.gameBoucle();
	}

	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public View             getView          () { return this.view;                              }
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
	public void majModelEnemies   () { this.gameLogic.majModelEnemies   (); }

	public void stop()
	{
		this.gameLogic.stopThreads();
	}

}
