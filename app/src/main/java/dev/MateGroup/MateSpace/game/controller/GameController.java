package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import dev.MateGroup.MateSpace.activities.GameActivity;
import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.model.entity.enemy.Enemy;
import dev.MateGroup.MateSpace.game.model.entity.projectile.Projectile;
import dev.MateGroup.MateSpace.game.model.entity.spaceship.Spaceship;
import dev.MateGroup.MateSpace.game.model.thread.ThreadEnemies;
import dev.MateGroup.MateSpace.game.model.thread.ThreadGame;
import dev.MateGroup.MateSpace.game.model.thread.ThreadMouvement;
import dev.MateGroup.MateSpace.game.model.thread.ThreadProjectile;
import dev.MateGroup.MateSpace.game.view.View;

import java.util.List;

public class GameController extends BaseController
{
	/*╔════════════════════════╗*/
	/*║     Constructeur       ║*/
	/*╚════════════════════════╝*/
	public GameController( Context  context )
	{
		super( context );
		super.gameBoucle();
	}

}
