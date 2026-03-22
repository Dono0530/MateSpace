package dev.MateGroup.MateSpace.game.model.entity.projectile;

import android.graphics.Color;
import android.graphics.Path;

import dev.MateGroup.MateSpace.game.model.entity.Entity;

public class Projectile extends Entity
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private ProjectileType projectileType;
	private int            degat;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public Projectile( int degat, float posX, float posY, float size, ProjectileType projectileType, int color )
	{
		super(posX, posY, size, color);
		this.degat          = degat;
		this.projectileType = projectileType;
	}

	public Projectile(float posX, float posY)
	{
		this( 15, posX, posY, 10f, ProjectileType.DEFAULT, Color.YELLOW );
	}

	/*╔════════════════════════╗*/
	/*║   Accesseurs/Setters   ║*/
	/*╚════════════════════════╝*/
	public synchronized int            getDegat         () { return this.degat;          }
	public synchronized ProjectileType getProjectileType() { return this.projectileType; }

	public void           setDegat (int degat) { this.degat = degat; }

	/*╔════════════════════════╗*/
	/*║   Abstract méthodes    ║*/
	/*╚════════════════════════╝*/
	@Override
	protected Path buildPath() { return this.projectileType.createPath(this.posX, this.posY, this.size); }

}
