package dev.MateGroup.MateSpace.interfaces;

import dev.MateGroup.MateSpace.game.view.input.InputManager;

public interface IView
{
	InputManager getInputManager();
	void invalidate();
	android.content.Context getContext();
}
