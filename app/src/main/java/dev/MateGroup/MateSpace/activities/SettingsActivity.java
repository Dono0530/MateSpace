package dev.MateGroup.MateSpace.activities;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import dev.MateGroup.MateSpace.R;
import dev.MateGroup.MateSpace.Saves.Save;
import dev.MateGroup.MateSpace.settings.Settings;

import java.util.Locale;

public class SettingsActivity extends AppCompatActivity
{
	private TextView txtViewFPSMax;
	private Spinner  spinnerLang;

	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		super.onCreate      ( savedInstanceState         );
		EdgeToEdge.enable   ( this   );
		super.setContentView( R.layout.activity_settings );

		/*╔════════════════════════╗*/
		/*║   Attributs            ║*/
		/*╚════════════════════════╝*/
		RadioButton radioMouv1 = findViewById( R.id.RadioMouv1 );
		RadioButton radioMouv2 = findViewById( R.id.RadioMouv2 );
		SeekBar     seekBarFPS = findViewById( R.id.SeekBarFPS );
		Button      btnRetour  = findViewById( R.id.btnRetour  );

		this.txtViewFPSMax     = findViewById( R.id.FPSMax     );
		this.spinnerLang       = findViewById( R.id.spinnerLang );

		if (! Settings.getUtiliserGyro() ) { radioMouv1.setChecked( true ); }
		else                               { radioMouv2.setChecked( true ); }


		seekBarFPS.setProgress( Settings.getFPS() );
		this.txtViewFPSMax.setText( getString( R.string.CategFPS, Settings.getFPS() ) );

		switch (Save.loadLang(this))
		{
			case "fr": this.spinnerLang.setSelection( 0 ); break;
			case "de": this.spinnerLang.setSelection( 2 ); break;
			case "it": this.spinnerLang.setSelection( 3 ); break;
			case "es": this.spinnerLang.setSelection( 4 ); break;
			case "zh": this.spinnerLang.setSelection( 5 ); break;
			default:   this.spinnerLang.setSelection( 1 ); break;
		}


		radioMouv1.setOnClickListener( v -> Save.saveGyro( this, false ) );
		radioMouv2.setOnClickListener( v -> Save.saveGyro( this, true )  );
		btnRetour.setOnClickListener ( v -> this.finish()                             );

		seekBarFPS.setOnSeekBarChangeListener( new SeekBar.OnSeekBarChangeListener()
		{
			@Override
			public void onProgressChanged( SeekBar seekBar, int progress, boolean fromUser )
			{
				SettingsActivity.this.txtViewFPSMax.setText( getString( R.string.CategFPS, progress ) );
				Save.saveFPS( SettingsActivity.this, progress );
			}
			@Override
			public void onStartTrackingTouch( SeekBar seekBar ) {}

			@Override
			public void onStopTrackingTouch( SeekBar seekBar ) {}
		} );

		this.spinnerLang.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
		{
			@Override
			public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
			{
				String langTag;

				switch ( position )
				{
					case 0: langTag = "fr"; break;
					case 2: langTag = "de"; break;
					case 3: langTag = "it"; break;
					case 4: langTag = "es"; break;
					case 5: langTag = "zh"; break;
					default:   langTag = "en"; break;
				}

				if ( langTag.equals( Locale.getDefault().getLanguage() ) ) { return; }

				LocaleListCompat appLocale = LocaleListCompat.forLanguageTags( langTag );
				AppCompatDelegate.setApplicationLocales( appLocale );
				Save.saveLang( SettingsActivity.this, langTag );
			}

			@Override
			public void onNothingSelected(AdapterView<?> parent) {}
		});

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
