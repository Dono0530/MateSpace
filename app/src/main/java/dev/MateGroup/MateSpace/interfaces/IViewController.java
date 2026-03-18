package dev.MateGroup.MateSpace.interfaces;

import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import android.content.Context;
import java.util.List;

public interface IViewController
{
	List<Enemy> getLstEnemies();
	List<Projectile> getLstProjectiles();
	Spaceship getSpaceship();
	boolean estGameOver();
	int getScore();
	int getScreenWidth();
	int getScreenHeight();
	Context getContext();
	void setScreenDimensions(int width, int height);
}

