package dev.MateGroup.MateSpace.interfaces;

import android.content.Context;

public interface IControllerForInput
{
	Context getContext     ();
	int     getScreenWidth ();
	int     getScreenHeight();
	float   getSpaceshipX  ();
	float   getSpaceshipY  ();

	void bougerSpaceship( float x, float y );
}
