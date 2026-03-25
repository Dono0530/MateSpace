package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import java.util.Collections;
import java.util.List;

import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.game.model.thread.*;

import dev.MateGroup.MateSpace.game.view.View;
import dev.MateGroup.MateSpace.interfaces.*;

public class BaseController implements IControllerForThread, IControllerForView, IControllerForInput
{
	/*╔════════════════════════╗*/
	/*║  Attributs             ║*/
	/*╚════════════════════════╝*/
	// Composants
	protected final View  VIEW;
	protected final Model MODEL;

	// Thread
	protected final ThreadGame       THREAD_GAME;
	protected final ThreadProjectile THREAD_PROJECTILE;
	protected final ThreadEnemies    THREAD_ENEMIES;
	protected final ThreadMouvement  THREAD_MOUVEMENT;

	// Game
	protected boolean estGameOver;

	/*╔════════════════════════╗*/
	/*║  Constructeur          ║*/
	/*╚════════════════════════╝*/
	public BaseController(Context context)
	{
		this.MODEL            = new Model( (IGameActivity) context );
		this.VIEW             = new View(this, context );

		this.THREAD_GAME       = new ThreadGame      ( this );
		this.THREAD_PROJECTILE = new ThreadProjectile( this );
		this.THREAD_ENEMIES    = new ThreadEnemies   ( this );
		this.THREAD_MOUVEMENT  = new ThreadMouvement ( this );

		this.estGameOver       = false;

		this.THREAD_GAME.start();
	}

	/*╔════════════════════════╗*/
	/*║  Getters/Setters       ║*/
	/*╚════════════════════════╝*/
	public void setGameOver(boolean b) { this.estGameOver = b; }

	/*╔════════════════════════╗*/
	/*║  Gestion Thread        ║*/
	/*╚════════════════════════╝*/
	public void gameBoucle()
	{
		this.THREAD_PROJECTILE.start ();
		this.THREAD_ENEMIES   .start ();
		this.THREAD_MOUVEMENT .start ();
	}

	public void stop()
	{
		this.THREAD_GAME      .interrupt();
		this.THREAD_PROJECTILE.interrupt();
		this.THREAD_ENEMIES   .interrupt();
		this.THREAD_MOUVEMENT .interrupt();
	}

	/*╔════════════════════════╗*/
	/*║  Interface  : IThread  ║*/
	/*╚════════════════════════╝*/
	@Override public void majModel          () { this.MODEL.maj            (); }
	@Override public void majView           () { this.VIEW.invalidate       (); }
	@Override public void majModelProjectile() { this.MODEL.createProjectile(); }
	@Override public void majModelEnemies   () { this.MODEL.createEnemies   (); }

	/*╔════════════════════════╗*/
	/*║  Interface  : IView    ║*/
	/*╚════════════════════════╝*/
	@Override public View             getView          () { return this.VIEW;                      }
	@Override public List<Enemy     > getLstEnemies    () { return this.MODEL.getLstEnemies();     }
	@Override public List<Projectile> getLstProjectiles() { return this.MODEL.getLstProjectiles(); }
	@Override public Spaceship        getSpaceship     () { return this.MODEL.getSpaceship();      }
	@Override public int              getScreenWidth   () { return this.MODEL.getScreenWidth();    }
	@Override public int              getScreenHeight  () { return this.MODEL.getScreenHeight();   }
	@Override public boolean          estGameOver      () { return this.estGameOver;               }
	@Override public int              getScore         () { return this.MODEL.getScore();          }
	@Override public void             setScreenDimensions(int width, int height) { this.MODEL.setScreenDimensions(width, height); }
	@Override public void             bougerSpaceship   ( float posX , float posY  ) { this.MODEL.bougerSpaceship(posX, posY); }

	/*╔════════════════════════╗*/
	/*║  Interface  : IInput   ║*/
	/*╚════════════════════════╝*/
	@Override public float   getSpaceshipX () { return this.MODEL.getSpaceship().getPosX(); }
	@Override public float   getSpaceshipY () { return this.MODEL.getSpaceship().getPosY(); }
	@Override public Context getContext    () { return this.VIEW.getContext();           }
}
