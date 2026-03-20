package dev.MateGroup.MateSpace.settings;

import dev.MateGroup.MateSpace.Saves.Save;

public final class Settings
{
	private static int     FPS          = 60;
	private static boolean utiliserGyro = false;


	public static int getFPS()
	{
		return Settings.FPS;
	}

	public static boolean getUtiliserGyro()
	{
		return Settings.utiliserGyro;
	}

	public static void setUtiliserGyro( boolean utiliserGyro )
	{
		Settings.utiliserGyro = utiliserGyro;
	}

	public static void setFPS( int FPS )
	{
		Settings.FPS = FPS;
	}
}
