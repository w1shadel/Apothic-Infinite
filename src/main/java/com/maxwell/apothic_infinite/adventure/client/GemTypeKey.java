package com.maxwell.apothic_infinite.adventure.client;

import dev.shadowsoffire.apotheosis.adventure.loot.LootRarity;
import dev.shadowsoffire.apotheosis.adventure.socket.gem.Gem;

public record GemTypeKey(Gem gem, LootRarity rarity) {
}