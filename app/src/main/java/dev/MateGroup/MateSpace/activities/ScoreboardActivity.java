package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;

import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import dev.MateGroup.MateSpace.R;
import dev.MateGroup.MateSpace.Saves.Save;

public class ScoreboardActivity extends AppCompatActivity
{

	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		super.onCreate( savedInstanceState           );
		setContentView( R.layout.activity_scoreboard );

		/*╔════════════════════════╗*/
		/*║   Catégorie Scores     ║*/
		/*╚════════════════════════╝*/
		TextView txtScoreMax  = findViewById( R.id.txtScoreMax );
		TextView txtScoreMoy  = findViewById( R.id.txtScoreMoy );
		TextView txtLastScore = findViewById( R.id.txtLastScore );

		/*╔════════════════════════╗*/
		/*║   Catégorie Parties    ║*/
		/*╚════════════════════════╝*/
		TextView txtNbPlayed   = findViewById( R.id.txtNbPlayed );
		TextView txtTimePlayed = findViewById( R.id.txtTimePlayed );

		/*╔════════════════════════╗*/
		/*║      BTN Retour        ║*/
		/*╚════════════════════════╝*/
		Button btnRetour = findViewById( R.id.btnRetour );
		btnRetour.setOnClickListener( v -> this.finish() );

		txtScoreMax.setText( "Score Maximal : " + Save.loadScoreMax( this ) );
		txtScoreMoy.setText( "Score Moyen   : " + Save.loadScoreMoy( this ) );
		txtLastScore.setText( "Dernier Score : " + Save.loadScore( this ) );

		txtNbPlayed.setText( "Nombre de parties jouées : " + Save.loadNbGames( this ) );

		int TempsJeux = Save.loadTimePlayed(this);

		if (TempsJeux >= 3600)
		{
			int heures = TempsJeux / 3600;
			txtTimePlayed.setText( "Temps de jeu : " + heures + "h" );
		}
		else if (TempsJeux >= 60)
		{
			int minutes  = TempsJeux / 60;
			int secondes = TempsJeux % 60;
			txtTimePlayed.setText( "Temps de jeu : " + minutes + "min " + secondes + "s" );
		}
		else
		{
			txtTimePlayed.setText( "Temps de jeu : " + TempsJeux + "s" );
		}


	}
}