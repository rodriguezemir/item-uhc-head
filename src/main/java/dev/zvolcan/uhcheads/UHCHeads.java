package dev.zvolcan.uhcheads;

import com.destroystokyo.paper.profile.ProfileProperty;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import io.papermc.paper.datacomponent.item.ResolvableProfile;
import io.papermc.paper.datacomponent.item.UseCooldown;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.plugin.java.JavaPlugin;

/** Main plugin class for UHC Heads. */
public final class UHCHeads extends JavaPlugin implements Listener {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();
    private static final String MESSAGES_FILE = "messagess.yml";

    private NamespacedKey headKey;
    private FileConfiguration messages;

    @Override
    public void onEnable() {
        headKey = new NamespacedKey(this, "uhc_head");
        saveDefaultConfig();
        saveResource(MESSAGES_FILE, false);
        reloadPluginFiles();
        getServer().getPluginManager().registerEvents(this, this);
        registerCommands();
        getLogger().info("UHCHeads enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("UHCHeads disabled.");
    }

    private void reloadPluginFiles() {
        reloadConfig();
        messages = YamlConfiguration.loadConfiguration(getDataFolder().toPath()
            .resolve(MESSAGES_FILE).toFile());
    }

    private void registerCommands() {
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(
                Commands.literal("uhcheads")
                    .then(Commands.literal("give")
                        .then(Commands.argument("player", ArgumentTypes.player())
                            .executes(this::giveHead)))
                    .then(Commands.literal("reload").executes(this::reloadPlugin))
                    .build(),
                stringValue("commands.description", "UHC Heads commands"));
        });
    }

    private int giveHead(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSender sender = context.getSource().getSender();
        if (!hasPermission(sender, "permissions.give")) {
            sendMessage(sender, "no-permission");
            return 0;
        }

        PlayerSelectorArgumentResolver resolver = context.getArgument(
            "player", PlayerSelectorArgumentResolver.class);
        Player target = resolver.resolve(context.getSource()).getFirst();
        target.getInventory().addItem(createHead());
        sendMessage(sender, "give.sender", Map.of("target", target.getName()));
        if (target != sender) {
            sendMessage(target, "give.target", Map.of("sender", sender.getName()));
        }
        return Command.SINGLE_SUCCESS;
    }

    private int reloadPlugin(CommandContext<CommandSourceStack> context) {
        CommandSender sender = context.getSource().getSender();
        if (!hasPermission(sender, "permissions.reload")) {
            sendMessage(sender, "no-permission");
            return 0;
        }

        reloadPluginFiles();
        sendMessage(sender, "reload.success");
        return Command.SINGLE_SUCCESS;
    }

    private boolean hasPermission(CommandSender sender, String path) {
        return sender.hasPermission(stringValue(path, ""));
    }

    private ItemStack createHead() {
        Material material = Material.matchMaterial(stringValue(
            "item.material", Material.HONEY_BOTTLE.name()));
        if (material == null) {
            material = Material.HONEY_BOTTLE;
        }

        ItemStack item = new ItemStack(material);
        item.setData(DataComponentTypes.ITEM_MODEL, readKey(
            "item.item-model", "minecraft:item/player_head"));
        item.setData(DataComponentTypes.PROFILE, createProfile());
        item.setData(DataComponentTypes.USE_COOLDOWN, UseCooldown.useCooldown(
            positiveFloat("item.cooldown-seconds", 10.0f))
            .cooldownGroup(readKey("item.cooldown-group", "uhcheads:head"))
            .build());

        Consumable consumable = item.getData(DataComponentTypes.CONSUMABLE);
        if (consumable != null) {
            item.setData(DataComponentTypes.CONSUMABLE, consumable.toBuilder()
                .sound(readKey("item.consume-sound", "minecraft:entity.generic.eat"))
                .build());
        }

        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        meta.displayName(deserialize(stringValue(
            "item.name", "<gradient:#f6c945:#ff8c42><bold>UHC Head</bold></gradient>")));
        List<Component> lore = getConfig().getStringList("item.lore").stream()
            .map(this::deserialize)
            .toList();
        meta.lore(lore);
        meta.getPersistentDataContainer().set(headKey, PersistentDataType.BYTE, (byte) 1);
        if (!item.setItemMeta(meta)) {
            getLogger().warning("Could not apply UHC Head item metadata.");
        }
        return item;
    }

    private ResolvableProfile createProfile() {
        String profileName = stringValue("item.profile.name", "MHF_Question");
        String uuidText = stringValue("item.profile.uuid", "");

        ResolvableProfile.Builder builder = ResolvableProfile.resolvableProfile().name(profileName);
        if (!uuidText.isBlank()) {
            builder.uuid(UUID.fromString(uuidText));
        }
        String textureValue = stringValue("item.profile.texture-value", "");
        if (!textureValue.isBlank()) {
            String signature = stringValue("item.profile.texture-signature", "");
            builder.addProperty(new ProfileProperty(
                "textures", textureValue, signature.isBlank() ? null : signature));
        }
        return builder.build();
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    private void onPlayerItemConsume(PlayerItemConsumeEvent event) {
        ItemMeta meta = event.getItem().getItemMeta();
        if (meta == null || !meta.getPersistentDataContainer()
            .has(headKey, PersistentDataType.BYTE)) {
            return;
        }

        event.getPlayer().addPotionEffect(effect(
            PotionEffectType.REGENERATION, "effects.regeneration"));
        event.getPlayer().addPotionEffect(effect(
            PotionEffectType.ABSORPTION, "effects.absorption"));
    }

    private PotionEffect effect(PotionEffectType type, String path) {
        int durationSeconds = Math.max(1, getConfig().getInt(path + ".duration-seconds", 5));
        int level = Math.max(1, getConfig().getInt(path + ".level", 1));
        return new PotionEffect(type, durationSeconds * 20, level - 1, true, true, true);
    }

    private float positiveFloat(String path, float defaultValue) {
        return Math.max(0.1f, (float) getConfig().getDouble(path, defaultValue));
    }

    private String stringValue(String path, String defaultValue) {
        String value = getConfig().getString(path);
        return value == null ? defaultValue : value;
    }

    private Key readKey(String path, String defaultValue) {
        String value = stringValue(path, defaultValue);
        try {
            return Key.key(value);
        } catch (IllegalArgumentException exception) {
            getLogger().warning("Invalid key at " + path + ": " + value
                + ". Using " + defaultValue);
            return Key.key(defaultValue);
        }
    }

    private Component deserialize(String value) {
        return MINI_MESSAGE.deserialize(value == null ? "" : value);
    }

    private void sendMessage(CommandSender sender, String path) {
        sendMessage(sender, path, Map.of());
    }

    private void sendMessage(CommandSender sender, String path, Map<String, String> placeholders) {
        String raw = messages.getString(path);
        if (raw == null) {
            raw = "<red>Missing message: " + path;
        }
        TagResolver[] resolvers = placeholders.entrySet().stream()
            .map(entry -> Placeholder.unparsed(entry.getKey(), entry.getValue()))
            .toArray(TagResolver[]::new);
        sender.sendMessage(MINI_MESSAGE.deserialize(raw, resolvers));
    }
}
