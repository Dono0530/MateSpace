package dev.MateGroup.MateSpace.Saves;

import android.content.Context;
import android.content.SharedPreferences;
import dev.MateGroup.MateSpace.settings.Settings;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import static android.content.Context.MODE_PRIVATE;

public final class Save
{
	public static void saveScore(Context context, int score)
	{

		if (loadScoreMax( context ) < score)
		{
			Save.saveScoreMax( context, score );
		}
		//uniquement le dernier score
		SharedPreferences spScore = context.getSharedPreferences("Score",MODE_PRIVATE);
		SharedPreferences.Editor editor = spScore.edit();
		editor.putInt("Score", score);
		editor.apply();

		//tous les scores
		SharedPreferences spScores = context.getSharedPreferences("Scores",MODE_PRIVATE);
		List<Integer>     lstScores     = new ArrayList<Integer>(Save.loadScores( context));

		lstScores.add(score);

		StringBuilder     str      = new StringBuilder();
		for (Integer i : lstScores)
		{
			str.append(i).append(",");
		}
		spScores.edit().putString("string", str.toString()).apply();

	}

	public static List<Integer> loadScores( Context context)
	{
		SharedPreferences spScores    = context.getSharedPreferences("Scores",MODE_PRIVATE);
		List<Integer>     lstScores   = new ArrayList<Integer>();
		String            savedString = spScores.getString("string", "");
		StringTokenizer   st          = new StringTokenizer( savedString, ",");

		while(st.hasMoreTokens())
		{
			String token = st.nextToken();
			if(!token.isEmpty())
			{
				lstScores.add( Integer.parseInt(token));
			}
		}

		return lstScores;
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

	public static int loadScoreMoy(Context context)
	{
		List<Integer> lstScores = Save.loadScores( context );
		int           somme     = 0;
		if (lstScores.isEmpty()) {return somme;}

		for (Integer score : lstScores)
		{
			somme += score;
		}

		return somme / lstScores.size();
	}

	public static int loadNbGames( Context context )
	{
		return Save.loadScores( context ).size();
	}

	public static void saveTimePlayed( Context context, int timePlayed )
	{
		SharedPreferences        spTimePlayed = context.getSharedPreferences("TimePlayed",MODE_PRIVATE);
		SharedPreferences.Editor editor       = spTimePlayed.edit();

		int timeGlobal = Save.loadTimePlayed(context) + timePlayed;

		editor.putInt("TimePlayed", timeGlobal) ;
		editor.apply();
	}

	public static int loadTimePlayed( Context context )
	{
		SharedPreferences spTimePlayed = context.getSharedPreferences("TimePlayed",MODE_PRIVATE);
		return spTimePlayed.getInt("TimePlayed", 0);
	}
}