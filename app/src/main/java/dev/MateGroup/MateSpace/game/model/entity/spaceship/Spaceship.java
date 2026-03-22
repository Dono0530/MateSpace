package dev.MateGroup.MateSpace.game.model.entity.spaceship;

import android.graphics.Color;
import android.graphics.Path;

import dev.MateGroup.MateSpace.game.model.entity.Entity;

public class Spaceship extends Entity
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private final SpaceshipType spaceshipType;
	private int           pv;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public Spaceship(int pv, float posX, float posY, float size, SpaceshipType spaceshipType, int color)
	{
		super(posX, posY, size, color);
		this.pv            = pv;
		this.spaceshipType = spaceshipType;
	}

	public Spaceship(int pv, int posX, int posY)
	{
		this(pv, posX, posY,120f, SpaceshipType.DEFAULT, Color.BLUE );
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
	@Override
	protected Path buildPath() { return this.spaceshipType.createPath(this.posX, this.posY, this.size); }

}