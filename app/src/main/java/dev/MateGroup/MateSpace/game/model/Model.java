package dev.MateGroup.MateSpace.game.model;

import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.game.model.entity.Enemie;
import dev.MateGroup.MateSpace.game.model.entity.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.Spaceship;

import java.util.ArrayList;
import java.util.List;

public class Model
{
	/*╔════════════════════════╗*/
	/*║       Attribut         ║*/
	/*╚════════════════════════╝*/

	private final GameController ctrl;

	private List<Enemie>     lstEnemies;
	private List<Projectile> lstProjectiles;
	private Spaceship        spaceship;

	/*╔════════════════════════╗*/
	/*║     Controlleur        ║*/
	/*╚════════════════════════╝*/
	public Model( GameController ctrl )
	{
		this.ctrl = ctrl;

		this.spaceship = new Spaceship( 0, 100, 300 );
		this.lstEnemies = new ArrayList<Enemie>();
		this.lstProjectiles = new ArrayList<Projectile>();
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


	/*╔════════════════════════╗*/
	/*║   Getters/Setters      ║*/
	/*╚════════════════════════╝*/
	public List<Enemie> getLstEnemies()
	{
		return lstEnemies;
	}

	public void setLstEnemies( List<Enemie> lstEnemies )
	{
		this.lstEnemies = lstEnemies;
	}

	public List<Projectile> getLstProjectiles()
	{
		return lstProjectiles;
	}

	public void setLstProjectiles( List<Projectile> lstProjectiles )
	{
		this.lstProjectiles = lstProjectiles;
	}

	public Spaceship getSpaceship()
	{
		return spaceship;
	}

	public void setSpaceship( Spaceship spaceship )
	{
		this.spaceship = spaceship;
	}
}
