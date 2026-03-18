package dev.MateGroup.MateSpace.game.model.entity.enemy;

import android.graphics.Color;
import android.graphics.Path;

import dev.MateGroup.MateSpace.game.model.entity.Entity;

public class Enemy extends Entity
{
	/*╔════════════════════════╗*/
	/*║   Attributs            ║*/
	/*╚════════════════════════╝*/
	private EnemyType enemyType;
	private int       pv       ;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public Enemy( int pv, float posX, float posY, float size, EnemyType enemyType, int color )
	{
		super(posX, posY, size, color);
		this.pv        = pv;
		this.enemyType = enemyType;
	}

	public Enemy( int pv, float posY, float posX )
	{
		this( pv, posX, posY, 50f, EnemyType.ASTEROIDE, Color.RED );
	}

	/*╔════════════════════════╗*/
	/*║   Accesseurs/Setters   ║*/
	/*╚════════════════════════╝*/
	public synchronized int       getPv       () { return this.pv;       }
	public synchronized EnemyType getEnemyType() { return this.enemyType; }

	public void       setPv       (int pv) { this.pv = pv; }

	/*╔════════════════════════╗*/
	/*║   Abstract méthodes    ║*/
	/*╚════════════════════════╝*/
	public Path getPath () { return this.enemyType.createPath   ( this.posX, this.posY, this.size ); }
}
