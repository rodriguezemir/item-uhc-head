import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new PlayerDeathListener(), this);
        getLogger().info("UHC Heads plugin enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("UHC Heads plugin disabled!");
    }
}