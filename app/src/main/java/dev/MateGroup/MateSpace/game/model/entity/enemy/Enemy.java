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
	private int       score    ;

	/*╔════════════════════════╗*/
	/*║   Constructeur         ║*/
	/*╚════════════════════════╝*/
	public Enemy( int pv, int score, float posY,  float posX, float size, EnemyType enemyType, int color )
	{
		super(posX, posY, size, color);
		this.pv        = pv;
		this.score     = score;
		this.enemyType = enemyType;
	}

	public Enemy( int pv, int score, float posY, float posX )
	{
		this( pv, score, posY, posX, 50f, EnemyType.ASTEROIDE, Color.RED );
	}

	/*╔════════════════════════╗*/
	/*║   Accesseurs/Setters   ║*/
	/*╚════════════════════════╝*/
	public synchronized int       getPv       () { return this.pv;        }
	public synchronized int       getScore    () { return this.score;     }
	public synchronized EnemyType getEnemyType() { return this.enemyType; }

	public void       setPv       (int pv) { this.pv = pv; }

	/*╔════════════════════════╗*/
	/*║   Abstract méthodes    ║*/
	/*╚════════════════════════╝*/
	@Override
	protected Path buildPath() { return this.enemyType.createPath(this.posX, this.posY, this.size); }
}
