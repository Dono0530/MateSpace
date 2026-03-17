package dev.MateGroup.MateSpace.game.model;

import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.Spaceship;

import java.util.ArrayList;
import java.util.List;

public class Model
{
	/*╔════════════════════════╗*/
	/*║       Attributs        ║*/
	/*╚════════════════════════╝*/
	private List<Enemie>     lstEnemies;
	private List<Projectile> lstProjectiles;
	private Spaceship        spaceship;
	private boolean          utiliserGyro;

	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public Model( )
	{
		this.spaceship      = new Spaceship( 0, 100, 300 );
		this.lstEnemies     = new ArrayList<Enemie>();
		this.lstProjectiles = new ArrayList<Projectile>();
		this.utiliserGyro   = false;
	}

	/*╔════════════════════════╗*/
	/*║       Méthodes         ║*/
	/*╚════════════════════════╝*/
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
	public List<Enemie> getLstEnemies()                          { return lstEnemies;            }
	public void         setLstEnemies( List<Enemie> lstEnemies ) { this.lstEnemies = lstEnemies; }

	public List<Projectile> getLstProjectiles()                                  { return lstProjectiles;                }
	public void             setLstProjectiles( List<Projectile> lstProjectiles ) { this.lstProjectiles = lstProjectiles; }

	public Spaceship getSpaceship()                      { return this.spaceship;      }
	public void      setSpaceship( Spaceship spaceship ) { this.spaceship = spaceship; }

	public boolean utiliserGyro()                       { return this.utiliserGyro;         }
	public void    setUtiliserGyro(boolean utiliserGyro){ this.utiliserGyro = utiliserGyro; }
}
