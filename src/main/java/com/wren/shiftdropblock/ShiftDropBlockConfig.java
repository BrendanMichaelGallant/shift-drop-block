package com.wren.shiftdropblock;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("shiftdropblock")
public interface ShiftDropBlockConfig extends Config
{
    @ConfigItem(
            keyName = "protectedSlots",
            name = "Protected slots",
            description = "Comma-separated inventory slot indices (0-27) to block from being dropped"
    )
    default String protectedSlots()
    {
        return "0";
    }

    @ConfigItem(
            keyName = "protectedItemIds",
            name = "Protected item IDs",
            description = "Comma-separated item IDs to block from being dropped (used when 'Protect by item ID' is on)"
    )
    default String protectedItemIds()
    {
        return "";
    }

    @ConfigItem(
            keyName = "useItemIds",
            name = "Protect by item ID",
            description = "If on, uses item IDs instead of slot indices. Survives inventory rearranging."
    )
    default boolean useItemIds()
    {
        return false;
    }
}