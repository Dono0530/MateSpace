package dev.MateGroup.MateSpace.game.model.entity.spaceship;

import android.graphics.Path;

import dev.MateGroup.MateSpace.game.model.entity.Entity;

public class Spaceship extends Entity
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private SpaceshipType spaceshipType;
	private int           pv;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public Spaceship( int pv, float posX, float posY, float size, SpaceshipType projectileType )
	{
		super(posX, posY, size);
		this.pv            = pv;
		this.spaceshipType = projectileType;
	}

	public Spaceship( int pv, int posX, int posY )
	{
		this( pv, posX, posY, 120f, SpaceshipType.DEFAULT );
	}


	/*╔════════════════════════╗*/
	/*║   Accesseurs/Setters   ║*/
	/*╚════════════════════════╝*/
	public synchronized int           getPv             () { return this.pv;           }
	public synchronized SpaceshipType getSpaceshipType  () { return this.spaceshipType; }

	public void          setPv (int pv) { this.pv = pv; }

	/*╔════════════════════════╗*/
	/*║   Abstract méthodes    ║*/
	/*╚════════════════════════╝*/
	public Path getPath () { return this.spaceshipType.createPath   ( this.posX, this.posY, this.size ); }

}