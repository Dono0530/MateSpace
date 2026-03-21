package dev.MateGroup.MateSpace.Saves;

import android.content.Context;
import android.content.SharedPreferences;
import dev.MateGroup.MateSpace.settings.Settings;

import static android.content.Context.MODE_PRIVATE;

public final class Save
{
	public static void saveScore(Context context, int score)
	{

		if (loadScoreMax( context ) < score)
		{
			Save.saveScoreMax( context, score );
		}

		SharedPreferences spScore = context.getSharedPreferences("Score",MODE_PRIVATE);
		SharedPreferences.Editor editor = spScore.edit();
		editor.putInt("Score", score);
		editor.apply();

	}

	public static void saveScoreMax( Context context, int scoreMax )
	{
		SharedPreferences spScore = context.getSharedPreferences("ScoreMax",MODE_PRIVATE);
		SharedPreferences.Editor editor = spScore.edit();
		editor.putInt("ScoreMax", scoreMax);
		editor.apply();
	}

	public static void saveFPS( Context context, int FPS )
	{
		SharedPreferences spFPS = context.getSharedPreferences("FPS",MODE_PRIVATE);

		SharedPreferences.Editor editor = spFPS.edit();
		editor.putInt("FPS",FPS);
		editor.apply();

		Settings.setFPS( FPS );

	}

	public static void saveGyro( Context context, boolean gyro )
	{
		SharedPreferences spGyro = context.getSharedPreferences("Gyro",MODE_PRIVATE);

		SharedPreferences.Editor editor = spGyro.edit();
		editor.putBoolean("Gyro", gyro);
		editor.apply();

		Settings.setUtiliserGyro( gyro );
	}


	public static void loadFPS( Context context )
	{
		SharedPreferences spFPS = context.getSharedPreferences("FPS",MODE_PRIVATE);
		Settings.setFPS( spFPS.getInt( "FPS", 60 ));
	}

	public static void loadGyro( Context context )
	{
		SharedPreferences spGyro = context.getSharedPreferences("Gyro",MODE_PRIVATE);
		Settings.setUtiliserGyro( spGyro.getBoolean("Gyro", false));
	}

	public static int loadScore( Context context )
	{
		SharedPreferences spScore = context.getSharedPreferences( "Score", MODE_PRIVATE );
		return spScore.getInt( "Score", 0 );
	}

	public static int loadScoreMax( Context context )
	{
		SharedPreferences spScore = context.getSharedPreferences( "ScoreMax", MODE_PRIVATE );
		return spScore.getInt( "ScoreMax", 0 );
	}
}