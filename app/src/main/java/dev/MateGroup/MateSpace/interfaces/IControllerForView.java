package dev.MateGroup.MateSpace.interfaces;

import android.content.Context;

import java.util.List;

import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.game.view.View;

public interface IControllerForView
{
	View             getView          ();
	List<Enemy     > getLstEnemies    ();
	List<Projectile> getLstProjectiles();
	Spaceship        getSpaceship     ();
	int              getScreenWidth   ();
	int              getScreenHeight  ();
	boolean          estGameOver      ();
	int              getScore         ();
	Context          getContext       ();

	void bougerSpaceship    ( float posX , float posY  );
	void setScreenDimensions( int   width, int   height);
}
