package com.GuideHelper;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("GuideHelper")
public interface GuideHelperConfig extends Config
{

	@ConfigItem(
			keyName = "guideData",
			name = "",
			description = "",
			hidden = true
	)
	default String guideData()
	{
		return "";
	}

	@ConfigItem(
			keyName = "guideData",
			name = "",
			description = ""
	)
	void guideData(String str);
}
