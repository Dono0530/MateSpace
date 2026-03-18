package dev.MateGroup.MateSpace.game.controller;

import android.content.Context;

import dev.MateGroup.MateSpace.activities.GameActivity;
import dev.MateGroup.MateSpace.game.view.View;

public class GameController extends BaseController
{
	public GameController(Context context)
	{
		this.gameLogic   = new GameLogic((GameActivity) context, this);
		this.view        = new View(context, this);
		this.estGameOver = false;
		this.gameBoucle();
	}
}

