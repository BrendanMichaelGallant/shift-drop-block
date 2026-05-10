package com.wren.shiftdropblock;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class ShiftDropBlockPluginTest
{
    public static void main(String[] args) throws Exception
    {
        ExternalPluginManager.loadBuiltin(ShiftDropBlockPlugin.class);
        RuneLite.main(args);
    }
}