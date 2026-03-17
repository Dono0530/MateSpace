package dev.MateGroup.MateSpace.game.model;

import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.Spaceship;
import dev.MateGroup.MateSpace.game.model.entity.enemyType.EnemyType;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

public class Model
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private List<Enemie>     lstEnemies;
	private List<Projectile> lstProjectiles;
	private Spaceship        spaceship;
	private int              screenWidth  = 1080;
	private int              screenHeight = 1920;
	private boolean          utiliserGyro;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public Model( )
	{
		this.spaceship      = new Spaceship( 0, 100, 300 );

		this.lstEnemies     = new CopyOnWriteArrayList<Enemie    >();
		this.lstProjectiles = new CopyOnWriteArrayList<Projectile>();
		this.spaceship      = new Spaceship( 0, 100, 300 );
		this.utiliserGyro   = false;
	}

	/*╔════════════════════════╗*/
	/*║       Méthodes         ║*/
	/*╚════════════════════════╝*/
	public void maj()
	{
		for( Projectile p : this.lstProjectiles ) { p.setPosY( p.getPosY() - 30 ); }
		for( Enemie     e : this.lstEnemies     ) { e.setPosY( e.getPosY() + 15 ); }

		this.lstProjectiles.removeIf(p -> p.getPosY() < 0);
		this.lstEnemies    .removeIf(e -> e.getPosY() > this.screenHeight);

		this.checkCollisions();
	}

	private void checkCollisions()
	{
		for( Projectile p : this.lstProjectiles )
		{
			for( Enemie e : this.lstEnemies )
			{
				if( e.possedePoint(p.getPosX(), p.getPosY()) )
				{
					e.setPv( e.getPv() - p.getDeagt() );
					this.lstProjectiles.remove(p);
					if( e.getPv() <= 0 ) { this.lstEnemies.remove(e);}

					break;
				}
			}
		}

		for( Enemie e : this.lstEnemies )
		{
			if( this.spaceship.possedePoint(e.getPosX(), e.getPosY()) )
			{
				this.spaceship.setPv( this.spaceship.getPv() - 20 );

				System.exit(0);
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
		this.lstEnemies.add ( new Enemie(30, -100f, randomX, 40f, EnemyType.ASTEROIDE));
	}
	public void bougerSpaceship( float x, float y )
	{
		this.spaceship.setPosX(x);
		//this.spaceship.setPosY(y);
	}


	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public List<Enemie>     getLstEnemies    () { return this.lstEnemies;     }
	public List<Projectile> getLstProjectiles() { return this.lstProjectiles; }
	public Spaceship        getSpaceship     () { return this.spaceship;      }
	public boolean          utiliserGyro     () { return this.utiliserGyro;   }

	public void    setScreenDimensions(int width, int height          ) { this.screenWidth    = width; this.screenHeight = height; }
	public void    setUtiliserGyro    (boolean          utiliserGyro  ) { this.utiliserGyro   = utiliserGyro;                      }
	public void    setLstProjectiles  (List<Projectile> lstProjectiles) { this.lstProjectiles = lstProjectiles;                    }
	public void    setLstEnemies      (List<Enemie>     lstEnemies    ) { this.lstEnemies     = lstEnemies;                        }
	public void    setSpaceship       (Spaceship        spaceship     ) { this.spaceship      = spaceship;   	                   }

}
