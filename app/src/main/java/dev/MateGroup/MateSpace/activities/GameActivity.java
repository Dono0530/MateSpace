package dev.MateGroup.MateSpace.activities;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import dev.MateGroup.MateSpace.Saves.Save;
import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.interfaces.IGameActivity;

public class GameActivity extends AppCompatActivity implements IGameActivity
{
	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	private long           debut;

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
		this.gameController.getView().getInputManager().activerGyro();

		this.debut = System.currentTimeMillis();
	}

	@Override
	protected void onPause()
	{
		super.onPause();
		this.gameController.getView().getInputManager().desactiverGyro();

		long tempsUtilisation = System.currentTimeMillis() - this.debut;
		Save.saveTimePlayed( this, (int) (tempsUtilisation / 1000) );
	}

	@Override
	public void onConfigurationChanged(@NonNull Configuration newConfig)
	{
		super.onConfigurationChanged(newConfig);
		this.activerFullscreen();
		if ( this.gameController != null ) { this.gameController.getView().invalidate(); }
	}

	private void activerFullscreen()
	{
		if ( Build.VERSION.SDK_INT >= Build.VERSION_CODES.R )
		{
			// Android 11+ : utiliser WindowInsetsController
			WindowInsetsController controller = getWindow().getInsetsController();
			if ( controller != null )
			{
				controller.hide( WindowInsets.Type.systemBars() );
				controller.setSystemBarsBehavior( WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE );
			}
		}
		else
		{
			// Anciennes versions : utiliser setSystemUiVisibility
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

	/*╔════════════════════════╗*/
	/*║   Méthodes : interface ║*/
	/*╚════════════════════════╝*/
	@Override
	public void stopActivity()
	{
		if ( this.gameController != null )
		{
			this.gameController.stop();
			this.gameController.setGameOver( true );
			this.gameController.getView().invalidate();
		}

		this.getWindow().getDecorView().postDelayed( () -> super.finish(), 2000 );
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