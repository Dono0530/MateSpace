package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;
import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.Spaceship;
import dev.MateGroup.MateSpace.game.model.thread.ThreadEnemies;
import dev.MateGroup.MateSpace.game.model.thread.ThreadGame;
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

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public GameController( Context context )
	{
		this.model            = new Model( );
		this.view             = new View             ( context , this );
		this.threadGame       = new ThreadGame       ( this           );
		this.threadProjectile = new ThreadProjectile ( this           );
		this.threadEnemies    = new ThreadEnemies    ( this           );
		this.gameBoucle();
	}

	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public View             getView          () { return this.view;                           }
	public List<Enemie>     getLstEnemies    () { return this.model.getLstEnemies    ();      }
	public List<Projectile> getLstProjectiles() { return this.model.getLstProjectiles();      }
	public Spaceship        getSpaceship     () { return this.model.getSpaceship     ();      }
	public float            getSpaceshipX    () { return this.model.getSpaceship().getPosX(); }
	public float            getSpaceshipY    () { return this.model.getSpaceship().getPosY(); }
	public boolean          utiliserGyro     () { return this.model.utiliserGyro();           }

	/*╔════════════════════════╗*/
	/*║   Méthodes             ║*/
	/*╚════════════════════════╝*/
	public void gameBoucle()
	{
		this.threadGame      .start ();
		this.threadProjectile.start ();
		this.threadEnemies   .start ();
	}
	public void bougerSpaceship( float x, float y ) { this.model.bougerSpaceship(x, y); }
	public void setScreenDimensions(int width, int height) { this.model.setScreenDimensions(width, height); }
	public void createEnemies() { this.model.createEnemies(); }

	public void maj ()
	{
		this.model.maj         ();
		this.view .invalidate  ();
	}
	public void majIhm  () { this.view.invalidate (); }
	public void majModelProjectile() { this.model.createProjectile(); }
	public void majModelEnemies   () { this.model.createEnemies   (); }


}
