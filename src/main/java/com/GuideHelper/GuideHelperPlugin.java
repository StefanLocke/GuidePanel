package com.GuideHelper;

import com.GuideHelper.model.Guide;
import com.GuideHelper.ui.GuidePanel;
import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.util.ImageUtil;

import java.awt.image.BufferedImage;
import java.util.LinkedList;

@Slf4j
@PluginDescriptor(
	name = "GuideHelper"
)
public class GuideHelperPlugin extends Plugin
{

	@Inject
	private ClientToolbar clientToolbar;

	@Inject
	private Client client;

	@Inject
	private GuideHelperConfig config;

	private GuidePanel panel;
	private NavigationButton navButton;


	@Override
	protected void startUp() throws Exception
	{

		panel = injector.getInstance(GuidePanel.class);
		LinkedList<Guide> guides = GuideService.initGuides(config);
		System.out.println("GUIDE DATA : " + guides);
		if (guides == null) {
			guides = new LinkedList<>();
		}

		panel.init(config,guides);

		final BufferedImage icon = ImageUtil.loadImageResource(getClass(), "StepHelp.png");

		navButton = NavigationButton.builder()
				.tooltip("GuideHelper")
				.icon(icon)
				.priority(7)
				.panel(panel)
				.build();

		clientToolbar.addNavigation(navButton);
	}

	@Override
	protected void shutDown() throws Exception
	{
		clientToolbar.removeNavigation(navButton);
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged)
	{

	}

	@Provides
	GuideHelperConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(GuideHelperConfig.class);
	}
}
