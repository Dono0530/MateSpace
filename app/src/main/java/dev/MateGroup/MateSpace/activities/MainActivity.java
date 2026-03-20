package dev.MateGroup.MateSpace.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import dev.MateGroup.MateSpace.R;
import dev.MateGroup.MateSpace.Saves.Save;
import dev.MateGroup.MateSpace.settings.Settings;


public class MainActivity extends AppCompatActivity
{
	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		Save.loadFPS(this);
		Save.loadGyro(this);

		super     .onCreate      ( savedInstanceState       );
		this      .setContentView( R.layout.activity_main   );

		Button btnPlay       = findViewById( R.id.btnPlay       );
		Button btnTuto       = findViewById( R.id.btnTuto       );
		Button btnScoreBoard = findViewById( R.id.btnScoreBoard );
		Button btnSettings   = findViewById( R.id.btnSettings   );
		Button btnExit       = findViewById( R.id.btnExit       );

		btnPlay.setOnClickListener( event -> {
			Intent intent = new Intent( MainActivity.this, GameActivity.class);
			startActivity(intent);
		});

		btnTuto.setOnClickListener( event -> {
			Intent intent = new Intent( MainActivity.this, TutorialActivity.class);
			startActivity(intent);
		});
		btnScoreBoard.setOnClickListener( event -> {/*
			Intent intent = new Intent( MainActivity.this, ScoreBoardActivity.class);
			startActivity(intent);*/
		});
		btnSettings.setOnClickListener( event -> {
			Intent intent = new Intent( MainActivity.this, SettingsActivity.class);
			startActivity(intent);
		});

		btnExit.setOnClickListener( event -> this.finish() );

	}

}