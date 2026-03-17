package dev.MateGroup.MateSpace.game.model.entity;


import android.graphics.Path;
import android.graphics.Region;

public abstract class Entity
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	protected float posX;
	protected float posY;
	protected float size;

	/*╔════════════════════════╗*/
	/*║   Constrcuteur         ║*/
	/*╚════════════════════════╝*/
	public Entity( float posX, float posY, float size )
	{
		this.posX = posX;
		this.posY = posY;
		this.size = size;
	}

	/*╔════════════════════════╗*/
	/*║   Accesseurs/Setters   ║*/
	/*╚════════════════════════╝*/
	public synchronized  float getPosX() { return this.posX; }
	public synchronized  float getPosY() { return this.posY; }
	public synchronized  float getSize() { return this.size; }

	public synchronized   void setPosX( float posX ) { this.posX = posX; }
	public synchronized   void setPosY( float posY ) { this.posY = posY; }

	/*╔════════════════════════╗*/
	/*║   Abstract méthodes    ║*/
	/*╚════════════════════════╝*/
    public abstract Path    getPath();

	public boolean containsPoint(float x, float y)
	{
		Path   path   = this.getPath();
		Region region = new Region  ();
		region.setPath (path, new Region ((int) (posX - size), (int) (posY - size), (int) (posX + size), (int) (posY + size)));

		return region.contains ((int) x, (int) y);
	}
}
