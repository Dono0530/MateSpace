package dev.MateGroup.MateSpace.game.model;

import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.interfaces.IGameActivity;
import dev.MateGroup.MateSpace.game.model.ui.GameUI;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

public class Model
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private  IGameActivity iGameActivity;
	private List<Enemy     > lstEnemies;
	private List<Projectile> lstProjectiles;
	private Spaceship        spaceship;
	private GameUI           gameUI;

	private int              screenWidth;
	private int              screenHeight;
	private boolean          utiliserGyro;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public Model( IGameActivity iGameActivity )
	{
		this.iGameActivity  = iGameActivity;
		this.lstEnemies     = new CopyOnWriteArrayList<Enemy     >();
		this.lstProjectiles = new CopyOnWriteArrayList<Projectile>();
		this.spaceship      = new Spaceship( 100, 100, 300 );
		this.gameUI         = new GameUI();

		this.utiliserGyro   = false;
	}

	/*╔════════════════════════╗*/
	/*║   Méthodes             ║*/
	/*╚════════════════════════╝*/
	public void maj()
	{
		for( Projectile p : this.lstProjectiles ) { p.setPosY( p.getPosY() - 30 ); }
		for( Enemy      e : this.lstEnemies     ) { e.setPosY( e.getPosY() + 15 ); }

		this.lstProjectiles.removeIf(p -> p.getPosY() < 0);
		this.lstEnemies    .removeIf(e -> e.getPosY() > this.screenHeight);

		this.checkCollisions();
	}

	private void checkCollisions()
	{
		for( Projectile p : this.lstProjectiles )
		{
			for( Enemy e : this.lstEnemies )
			{
				if( e.containsPoint( p.getPosX(), p.getPosY() ) )
				{
					e.setPv( e.getPv() - p.getDegat() );
					this.lstProjectiles.remove(p);

					if( e.getPv() <= 0 ) { this.lstEnemies.remove(e);}

					break;
				}
			}
		}

		for( Enemy e : this.lstEnemies )
		{
			if( this.spaceship.containsPointByPath(e.getPath()) )
			{
				this.spaceship.setPv( this.spaceship.getPv() - 20 );

				this.iGameActivity.stopActivity();
			}
		}
	}

	public void createProjectile()
	{
		this.lstProjectiles.add( new Projectile( this.spaceship.getPosX(), this.spaceship.getPosY() - 60 ) );
	}

	public void createEnemies()
	{
		float randomX = (float) (Math.random() * this.screenWidth);
		this.lstEnemies.add ( new Enemy(30, -100f, randomX ) );
	}
	public void bougerSpaceship( float x, float y )
	{
		this.spaceship.setPosX(x);
		//this.spaceship.setPosY(y);
	}


	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public List<Enemy     > getLstEnemies    () { return this.lstEnemies;     }
	public List<Projectile> getLstProjectiles() { return this.lstProjectiles; }
	public Spaceship        getSpaceship     () { return this.spaceship;      }
	public GameUI           getGameUI        () { return this.gameUI;         }
	public boolean          utiliserGyro     () { return this.utiliserGyro;   }
	public int              getScreenWidth   () { return this.screenWidth;    }
	public int              getScreenHeight  () { return this.screenHeight;   }

	public void    setScreenDimensions(int width, int height          ) { this.screenWidth    = width; this.screenHeight = height; }
	public void    setUtiliserGyro    (boolean          utiliserGyro  ) { this.utiliserGyro   = utiliserGyro;                      }
	public void    setLstProjectiles  (List<Projectile> lstProjectiles) { this.lstProjectiles = lstProjectiles;                    }
	public void    setLstEnemies      (List<Enemy     > lstEnemies    ) { this.lstEnemies     = lstEnemies;                        }
	public void    setSpaceship       (Spaceship        spaceship     ) { this.spaceship      = spaceship;   	                   }

}