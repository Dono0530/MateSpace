package dev.MateGroup.MateSpace.activities;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

import androidx.appcompat.app.AppCompatActivity;
import dev.MateGroup.MateSpace.game.controller.GameController;
import dev.MateGroup.MateSpace.game.controller.TutoController;
import dev.MateGroup.MateSpace.interfaces.IGameActivity;

public class GameActivity extends AppCompatActivity implements IGameActivity
{

	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	private GameController gameController;
	private TutoController tutoController;
	private boolean        estTutoriel;

	/*╔════════════════════════╗*/
	/*║   Run : Thread         ║*/
	/*╚════════════════════════╝*/
	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		this.estTutoriel = getIntent().getBooleanExtra("isTutorial", false);

		if ( this.estTutoriel )
		{
			this.tutoController = new TutoController(this);
			super.setContentView((View) this.tutoController.getView());
		}
		else
		{
			this.gameController = new GameController(this);
			super.setContentView((View) this.gameController.getView());
		}

		super.onCreate(savedInstanceState);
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
		if (this.estTutoriel && this.tutoController != null)
		{
			this.tutoController.getView().getInputManager().liberer();
		}
		else if (this.gameController != null)
		{
			this.gameController.getView().getInputManager().liberer();
		}
	}

	private void activerFullscreen()
	{
		if ( Build.VERSION.SDK_INT >= Build.VERSION_CODES.R )
		{
			// Android 11+ : utiliser WindowInsetsController
			WindowInsetsController controller = getWindow().getInsetsController();
			if ( controller != null )
			{
				controller.hide(WindowInsets.Type.systemBars());
				controller.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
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
		if (this.estTutoriel && this.tutoController != null)
		{
			this.tutoController.stop();
			this.tutoController.setGameOver(true);
			this.tutoController.getView().invalidate();
		}
		else if (this.gameController != null)
		{
			this.gameController.stop();
			this.gameController.setGameOver(true);
			this.gameController.getView().invalidate();
		}

		this.getWindow().getDecorView().postDelayed(() -> super.finish(), 2000);
	}

	@Override
	protected void onDestroy()
	{
		if ( this.estTutoriel && this.tutoController != null )
		{
			this.tutoController.stop();
		}
		else if ( this.gameController != null )
		{
			this.gameController.stop();
		}
		super.onDestroy();
	}

}