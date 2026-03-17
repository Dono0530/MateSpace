package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import dev.MateGroup.MateSpace.game.controller.GameController;

public class GameActivity extends AppCompatActivity
{
	private GameController gameController;

	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		this.gameController = new GameController( this );

		super.onCreate      ( savedInstanceState            );
		super.setContentView( this.gameController.getView() );
	}

	@Override
	protected void onPause()
	{
		super.onPause();
		this.gameController.getView().getInputManager().liberer();
	}
}