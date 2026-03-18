package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import dev.MateGroup.MateSpace.activities.GameActivity;
import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.game.model.thread.ThreadEnemies;
import dev.MateGroup.MateSpace.game.model.thread.ThreadGame;
import dev.MateGroup.MateSpace.game.model.thread.ThreadMouvement;
import dev.MateGroup.MateSpace.game.model.thread.ThreadProjectile;
import dev.MateGroup.MateSpace.game.view.View;

import java.util.List;

public class GameController
{
	/*╔════════════════════════╗*/
	/*║       Attribut         ║*/
	/*╚════════════════════════╝*/
	private View             view;
	private Model            model;
	private ThreadGame       threadGame;
	private ThreadProjectile threadProjectile;
	private ThreadEnemies    threadEnemies;
	private ThreadMouvement  threadMouvement;

	private boolean           estGameOver;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public GameController( Context  context )
	{
		this.model            = new Model( (GameActivity) context );
		this.view             = new View             ( context , this );
		this.threadGame       = new ThreadGame       ( this           );
		this.threadProjectile = new ThreadProjectile ( this           );
		this.threadEnemies    = new ThreadEnemies    ( this           );
		this.threadMouvement  = new ThreadMouvement  ( this           );
		this.estGameOver      = false;
		this.gameBoucle();
	}

	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public View             getView          () { return this.view;                           }
	public List<Enemy     > getLstEnemies    () { return this.model.getLstEnemies    ();      }
	public List<Projectile> getLstProjectiles() { return this.model.getLstProjectiles();      }
	public Spaceship        getSpaceship     () { return this.model.getSpaceship     ();      }
	public float            getSpaceshipX    () { return this.model.getSpaceship().getPosX(); }
	public float            getSpaceshipY    () { return this.model.getSpaceship().getPosY(); }
	public int              getScreenWidth   () { return this.model.getScreenWidth();         }
	public int              getScreenHeight  () { return this.model.getScreenHeight();        }
	public boolean          estGameOver      () { return this.estGameOver;                    }
	public void             setGameOver      ( boolean b ) { this.estGameOver = b;            }
	public int              getScore         () { return this.model.getScore();               }
	public Context          getContext       () { return this.view.getContext();              }

	/*╔════════════════════════╗*/
	/*║   Méthodes             ║*/
	/*╚════════════════════════╝*/
	public void gameBoucle()
	{
		this.threadGame      .start ();
		this.threadProjectile.start ();
		this.threadEnemies   .start ();
		this.threadMouvement .start ();
	}
	public void bougerSpaceship( float x, float y ) { this.model.bougerSpaceship(x, y); }
	public void setScreenDimensions(int width, int height) { this.model.setScreenDimensions(width, height); }

	public void maj               () { this.model.maj             (); }
	public void majIhm            () { this.view.invalidate       (); }
	public void majModelProjectile() { this.model.createProjectile(); }
	public void majModelEnemies   () { this.model.createEnemies   (); }

	public void stop()
	{
		this.threadGame      .interrupt();
		this.threadProjectile.interrupt();
		this.threadEnemies   .interrupt();
		this.threadMouvement .interrupt();
	}

}
