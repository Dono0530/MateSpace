package dev.MateGroup.MateSpace.Saves;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import dev.MateGroup.MateSpace.activities.TutorialActivity;
import dev.MateGroup.MateSpace.settings.Settings;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

import static android.content.Context.MODE_PRIVATE;

public final class Save
{
	/*╔════════════════════════╗*/
	/*║      Attributs         ║*/
	/*╚════════════════════════╝*/
	private static final String PREFS_FILE = "MateSpace_Saves";

	/*╔════════════════════════╗*/
	/*║   SharedPreferences    ║*/
	/*╚════════════════════════╝*/
	private static SharedPreferences getSharedPreferences( Context context )
	{
		return context.getSharedPreferences( PREFS_FILE, MODE_PRIVATE );
	}

	/*╔════════════════════════╗*/
	/*║      Gestion Score     ║*/
	/*╚════════════════════════╝*/
	public static void saveScore(Context context, int score)
	{
		if (context instanceof TutorialActivity ) { return; }

		Editor        editor    = Save.getSharedPreferences( context ).edit();
		List<Integer> lstScores = new ArrayList<>(Save.loadScores( context));
		StringBuilder strScores = new StringBuilder();


		if (loadScoreMax( context ) < score)
		{
			Save.saveScoreMax( context, score );
		}

		//uniquement le dernier score
		editor.putInt("Score", score).apply();

		//tous les scores
		lstScores.add(score);
		for (Integer i : lstScores)
		{
			strScores.append(i).append(",");
		}
		editor.putString("lstScores", strScores.toString()).apply();

	}

	//tous les scores
	private static List<Integer> loadScores( Context context )
	{
		String            savedString = Save.getSharedPreferences( context ).getString( "lstScores", "" );
		StringTokenizer   st          = new StringTokenizer( savedString, "," );
		List<Integer>     lstScores   = new ArrayList<>();


		while ( st.hasMoreTokens() )
		{
			String token = st.nextToken();
			if ( !token.isEmpty() )
			{
				lstScores.add( Integer.parseInt( token ) );
			}
		}

		return lstScores;
	}

	//Dernier score
	public static int loadScore( Context context )
	{
		return Save.getSharedPreferences( context ).getInt( "Score", 0 );
	}


	//Score max
	public static void saveScoreMax( Context context, int scoreMax )
	{
		SharedPreferences.Editor editor = Save.getSharedPreferences( context ).edit();
		editor.putInt( "ScoreMax", scoreMax ).apply();
	}

	public static int loadScoreMax( Context context )
	{
		return Save.getSharedPreferences( context ).getInt( "ScoreMax", 0 );
	}


	//Score moyen
	public static int loadScoreMoy( Context context )
	{
		List<Integer> lstScores = Save.loadScores( context );
		int           somme     = 0;
		if ( lstScores.isEmpty() ) { return somme; }

		for ( Integer score : lstScores )
		{
			somme += score;
		}

		return somme / lstScores.size();
	}

	/*╔════════════════════════╗*/
	/*║      Gestion FPS       ║*/
	/*╚════════════════════════╝*/

	public static void saveFPS( Context context, int FPS )
	{
		Editor editor = Save.getSharedPreferences( context ).edit();
		editor.putInt("FPS",FPS).apply();

		Settings.setFPS( FPS );
	}

	public static void loadFPS( Context context )
	{
		Settings.setFPS( Save.getSharedPreferences( context ).getInt( "FPS", 60 ));
	}

	/*╔════════════════════════╗*/
	/*║      Gestion Gyro      ║*/
	/*╚════════════════════════╝*/
	public static void saveGyro( Context context, boolean gyro )
	{
		Editor editor = Save.getSharedPreferences( context ).edit();
		editor.putBoolean("Gyro", gyro).apply();

		Settings.setUtiliserGyro( gyro );
	}

	public static void loadGyro( Context context )
	{
		Settings.setUtiliserGyro( Save.getSharedPreferences( context ).getBoolean("Gyro", false));
	}

	/*╔════════════════════════╗*/
	/*║      Gestion Lang      ║*/
	/*╚════════════════════════╝*/
	public static void saveLang( Context context, String lang )
	{
		Editor editor = Save.getSharedPreferences( context ).edit();
		editor.putString("Lang", lang).apply();
	}

	public static String loadLang( Context context )
	{
		return Save.getSharedPreferences( context ).getString( "Lang", Locale.getDefault().getLanguage() );
	}

	/*╔════════════════════════╗*/
	/*║    Gestion Parties     ║*/
	/*╚════════════════════════╝*/

	//Nombre de Parties
	public static int loadNbGames( Context context )
	{
		return Save.loadScores( context ).size();
	}

	//Temps de jeu
	public static void saveTimePlayed( Context context, int timePlayed )
	{
		Editor editor  = Save.getSharedPreferences( context ).edit();

		int timeGlobal = Save.loadTimePlayed( context ) + timePlayed;

		editor.putInt( "TimePlayed", timeGlobal ).apply();
	}

	public static int loadTimePlayed( Context context )
	{
		return Save.getSharedPreferences( context ).getInt("TimePlayed", 0);
	}

}