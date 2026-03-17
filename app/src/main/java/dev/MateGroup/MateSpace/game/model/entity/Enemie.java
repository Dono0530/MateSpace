package dev.MateGroup.MateSpace.game.model.entity;

import android.graphics.Path;
import dev.MateGroup.MateSpace.game.model.entity.enemyType.EnemyType;

public class Enemie
{
    /*---------------------------*/
    /* Attributs                 */
    /*---------------------------*/
    private int pv;
    private float posX;
    private float posY;
    private float size;
    private EnemyType type;

    /*---------------------------*/
    /* Constructeurs             */
    /*---------------------------*/
    public Enemie(int pv, float posY, float posX, float size, EnemyType type)
	{
        this.pv   = pv;
        this.posY = posY;
        this.posX = posX;
        this.size = size;
        this.type = type;
    }

    /*---------------------------*/
    /* Accesseurs/Modificateurs  */
    /*---------------------------*/
    public synchronized int   getPv  () { return this.pv;                           }
    public synchronized float getPosY() { return this.posY;                         }
    public synchronized float getPosX() { return this.posX;                         }
    public synchronized Path getPath () { return type.createPath(posX, posY, size); }

    public synchronized void setPv  (int   pv  ) { this.pv   = pv;   }
    public synchronized void setPosX(float posX) { this.posX = posX; }
    public synchronized void setPosY(float posY) { this.posY = posY; }

    public boolean possedePoint(float x, float y) { return type.containsPoint(x, y, posX, posY, size); }
}
