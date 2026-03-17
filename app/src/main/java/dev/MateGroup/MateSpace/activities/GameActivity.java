package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;
import android.view.View;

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

		activerFullscreen();
	}

	@Override
	protected void onResume()
	{
		super.onResume();
		activerFullscreen();
	}

	@Override
	protected void onPause()
	{
		super.onPause();
		this.gameController.getView().getInputManager().liberer();
	}

	private void activerFullscreen()
	{
		getWindow().getDecorView().setSystemUiVisibility(
			View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
			| View.SYSTEM_UI_FLAG_FULLSCREEN
			| View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
			| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
			| View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
			| View.SYSTEM_UI_FLAG_LAYOUT_STABLE
		);
	}
}