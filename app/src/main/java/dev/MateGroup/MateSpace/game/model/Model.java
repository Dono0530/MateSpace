package dev.MateGroup.MateSpace.game.model;

import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.Spaceship;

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
		this.spaceship = new Spaceship( 0, 100, 300 );

		this.lstEnemies = new CopyOnWriteArrayList<>();
		this.lstProjectiles = new CopyOnWriteArrayList<>();
		this.spaceship      = new Spaceship( 0, 100, 300 );
		this.utiliserGyro   = false;
	}

	/*╔════════════════════════╗*/
	/*║       Méthodes         ║*/
	/*╚════════════════════════╝*/
	public void maj()
	{
		for( Projectile p : this.lstProjectiles )
		{
			p.setPosY( p.getPosY() - 30 );
		}
		this.lstProjectiles.removeIf(p -> p.getPosY() < 0);
	}

	public void createProjectile()
	{
		this.lstProjectiles.add( new Projectile( this.spaceship.getPosX(), this.spaceship.getPosY() - 60 ) );
	}

	public void newEnemies()
	{
		this.lstEnemies.add( new Enemie() );
	}

	public void newProjectile()
	{
		this.lstProjectiles.add( new Projectile() );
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

	public boolean utiliserGyro()                       { return this.utiliserGyro;         }
	public void    setUtiliserGyro(boolean utiliserGyro){ this.utiliserGyro = utiliserGyro; }
	public void setLstProjectiles( List<Projectile> lstProjectiles ) { this.lstProjectiles = lstProjectiles; }
	public void setLstEnemies    ( List<Enemie>     lstEnemies     ) { this.lstEnemies     = lstEnemies;     }
	public void setSpaceship     ( Spaceship        spaceship      ) { this.spaceship      = spaceship;   	 }
	public void setScreenDimensions(int width, int height) { this.screenWidth = width; this.screenHeight = height; }
}
