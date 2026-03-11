package dev.MateGroup.MateSpace.activities;

import android.os.Bundle;
import android.util.DisplayMetrics;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import dev.MateGroup.MateSpace.game.model.Model;
import dev.MateGroup.MateSpace.game.view.View;

public class MainActivity extends AppCompatActivity
{

	@Override
	protected void onCreate( Bundle savedInstanceState )
	{
		super.onCreate(savedInstanceState);
		EdgeToEdge.enable(this);

		// Récupère la taille de l'écran
		DisplayMetrics metrics = new DisplayMetrics();
		getWindowManager().getDefaultDisplay().getMetrics(metrics);
		float w = metrics.widthPixels;
		float h = metrics.heightPixels;

		// Crée le modèle et la vue
		Model model    = new Model(w, h);
		View  gameView = new View(this, model);

		// Selon le cours : setContentView avec notre propre View
		setContentView(gameView);
	}

}