package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.interfaces.IGameActivity;

public class GameActivity extends AppCompatActivity implements IGameActivity
{
	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	private GameController gameController;

	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		this.gameController = new GameController( this );

		super.onCreate      ( savedInstanceState            );
		super.setContentView( this.gameController.getView() );

		this.activerFullscreen();
	}

	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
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

	/*╔════════════════════════╗*/
	/*║   Méthodes : interface ║*/
	/*╚════════════════════════╝*/
	@Override
	public void stopActivity()
	{
		super.finish();
	}

	@Override
	protected void onDestroy()
	{
		if (this.gameController != null)
		{
			this.gameController.stop();
		}
		super.onDestroy();
	}

}