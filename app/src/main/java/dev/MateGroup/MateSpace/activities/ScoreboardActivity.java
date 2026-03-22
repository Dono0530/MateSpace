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
		EdgeToEdge.enable   ( this     );
		super.onCreate      ( savedInstanceState           );
		super.setContentView( R.layout.activity_scoreboard );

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

		txtScoreMax.setText ( this.getString( R.string.ScoreMax  ) + " " + Save.loadScoreMax ( this ) );
		txtScoreMoy.setText ( this.getString( R.string.ScoreMoy  ) + " " + Save.loadScoreMoy ( this ) );
		txtLastScore.setText( this.getString( R.string.LastScore ) + " " + Save.loadScore    ( this ) );

		txtNbPlayed.setText ( this.getString( R.string.NbPlayed  ) + " " + Save.loadNbGames  ( this ) );

		int TempsJeux = Save.loadTimePlayed(this);

		if (TempsJeux >= 3600)
		{
			int heures = TempsJeux / 3600;
			txtTimePlayed.setText( this.getString( R.string.TimePlayed ) + " " + heures + "h" );
		}
		else if (TempsJeux >= 60)
		{
			int minutes  = TempsJeux / 60;
			int secondes = TempsJeux % 60;
			txtTimePlayed.setText( this.getString( R.string.TimePlayed ) + " " + minutes + "min " + secondes + "s" );
		}
		else
		{
			txtTimePlayed.setText( this.getString( R.string.TimePlayed ) + " " + TempsJeux + "s" );
		}

		/*╔════════════════════════╗*/
		/*║   Gestion Padding      ║*/
		/*╚════════════════════════╝*/
		ViewCompat.setOnApplyWindowInsetsListener( findViewById( R.id.bottom_sheet ), ( v, insets) ->
		{
			Insets systemBars = insets.getInsets( WindowInsetsCompat.Type.systemBars() );
			v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), systemBars.bottom);
			return insets;
		} );
	}
}