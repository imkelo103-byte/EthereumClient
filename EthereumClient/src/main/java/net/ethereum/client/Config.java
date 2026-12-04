package net.ethereum.client;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("ethereum.properties");

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(FILE)) {
            p.load(r);
        } catch (IOException e) {
            return;
        }
        for (Module m : Modules.ALL) {
            String v = p.getProperty(m.name);
            if (v != null) m.setEnabled(Boolean.parseBoolean(v));
        }
    }

    public static void save() {
        Properties p = new Properties();
        for (Module m : Modules.ALL) p.setProperty(m.name, Boolean.toString(m.isEnabled()));
        try (Writer w = Files.newBufferedWriter(FILE)) {
            p.store(w, "Ethereum Client");
        } catch (IOException e) {
            System.err.println("Ethereum: could not save config: " + e);
        }
    }

    private Config() {}
}
