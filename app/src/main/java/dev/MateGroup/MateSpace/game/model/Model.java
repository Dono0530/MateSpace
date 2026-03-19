package dev.MateGroup.MateSpace.game.model;

import android.graphics.Color;

import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.enemy.EnemyType;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.interfaces.IGameActivity;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

public class Model
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private IGameActivity    iGameActivity;
	private List<Enemy     > lstEnemies;
	private List<Projectile> lstProjectiles;
	private Spaceship        spaceship;
	private int              score;
	private int              screenWidth;
	private int              screenHeight;
	private boolean          utiliserGyro;
	private boolean          gameOverDeclenche;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public Model( IGameActivity iGameActivity )
	{
		this.iGameActivity     = iGameActivity;
		this.lstEnemies        = new CopyOnWriteArrayList<Enemy     >();
		this.lstProjectiles    = new CopyOnWriteArrayList<Projectile>();
		this.spaceship         = new Spaceship( 100, 100, 300 );
		this.gameOverDeclenche = false;
		this.score             = 0;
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

					if( e.getPv() <= 0 )
					{
						this.score += e.getScore();
						this.lstEnemies.remove(e);
					}

					break;
				}
			}
		}

		for( Enemy e : this.lstEnemies )
		{
			if( this.spaceship.containsPointByPath(e.getPath()) )
			{
				this.spaceship.setPv( this.spaceship.getPv() - 20 );

				if ( this.spaceship.getPv() <= 0 && !this.gameOverDeclenche )
				{
					this.gameOverDeclenche = true;
					this.iGameActivity.stopActivity();
				}
			}
		}
	}

	public void createProjectile()
	{
		this.lstProjectiles.add( new Projectile( this.spaceship.getPosX(), this.spaceship.getPosY() - 60 ) );
	}

	public void createEnemies()
	{
		float spawnEnemy = (float) (Math.random() * 100);

		float shipRadius = this.spaceship.getSize() / 2f;
		float padding    = Math.max(shipRadius, 50f);
		float minX       = padding;
		float maxX       = Math.max(minX, this.screenWidth - padding);
		float randomX    = minX + (float) (Math.random() * (maxX - minX));

		if      ( this.score < 150 ) this.lstEnemies.add( new Enemy(30, 15, -100f, randomX) );
		else if ( spawnEnemy > 90f ) this.lstEnemies.add( new Enemy(60, 60, randomX, -100f, 50, EnemyType.SPACESHIP_1, Color.DKGRAY ) );
		else if ( spawnEnemy > 80f ) this.lstEnemies.add( new Enemy(50, 50, randomX, -100f, 50, EnemyType.SPACESHIP_1, Color.LTGRAY ) );
		else if ( spawnEnemy > 70f ) this.lstEnemies.add( new Enemy(45, 40, randomX, -100f, 50, EnemyType.SPACESHIP_1, Color.GRAY   ) );
		else                         this.lstEnemies.add( new Enemy(40, 20, randomX, -100f, 50, EnemyType.ASTEROIDE  , Color.MAGENTA) );
	}
	public void bougerSpaceship( float x, float y )
	{
		this.spaceship.setPosX(x);
		this.spaceship.setPosY(y);
	}


	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public List<Enemy     > getLstEnemies    () { return this.lstEnemies;     }
	public List<Projectile> getLstProjectiles() { return this.lstProjectiles; }
	public Spaceship        getSpaceship     () { return this.spaceship;      }
	public int              getScreenWidth   () { return this.screenWidth;    }
	public int              getScreenHeight  () { return this.screenHeight;   }
	public int              getScore         () { return  this.score;         }

	public void    setScreenDimensions(int width, int height          ) { this.screenWidth    = width; this.screenHeight = height; }
	public void    setLstProjectiles  (List<Projectile> lstProjectiles) { this.lstProjectiles = lstProjectiles;                    }
	public void    setLstEnemies      (List<Enemy     > lstEnemies    ) { this.lstEnemies     = lstEnemies;                        }
	public void    setSpaceship       (Spaceship        spaceship     ) { this.spaceship      = spaceship;                         }

}