/*
 * Copyright (c) 2025, Melxin <https://github.com/melxin/>
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package net.runelite.client.plugins.example;

import com.google.inject.Provides;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.events.ConfigButtonClicked;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.plugins.openrl.api.game.MessageUtils;
import net.runelite.client.plugins.openrl.api.plugin.LoopedPlugin;
import org.pf4j.Extension;
import javax.inject.Inject;

@PluginDescriptor(
        name = "Looped plugin example",
        description = "An example of a looped plugin.",
        enabledByDefault = false,
        tags =
                {
                        "external",
                        "loop",
                        "plugin"
                }
)
@Slf4j
@Extension
public class LoopedPluginExample extends LoopedPlugin
{
    @Inject
    private LoopedPluginExampleConfig config;

    @Provides
    private LoopedPluginExampleConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(LoopedPluginExampleConfig.class);
    }

    @Override
    protected void startUp()
    {
    }

    @Override
    protected void shutDown()
    {
    }

    @Subscribe
    protected void onConfigButtonClicked(ConfigButtonClicked event)
    {
        if (!event.getGroup().equals("loopedpluginexample") || !event.getKey().equals("start"))
        {
            return;
        }
        log.info("Button clicked!");
        MessageUtils.addMessage("Button clicked!", ChatMessageType.GAMEMESSAGE);
    }

    @Override
    protected int loop()
    {
        log.info("Loop!");
        MessageUtils.addMessage("Loop!", ChatMessageType.GAMEMESSAGE);
        return 1000;
    }
}