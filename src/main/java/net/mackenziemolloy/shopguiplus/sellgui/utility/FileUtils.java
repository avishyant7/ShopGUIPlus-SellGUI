package net.mackenziemolloy.shopguiplus.sellgui.utility;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import net.mackenziemolloy.shopguiplus.sellgui.SellGUI;

public final class FileUtils {

    private FileUtils() {
    }

    public static void copy(InputStream in, File file) {
        if (in == null) {
            return;
        }

        try (InputStream input = in; OutputStream output = new FileOutputStream(file)) {
            input.transferTo(output);
        } catch (IOException ex) {
            SellGUI.getInstance().getLogger().severe("Failed to copy file '" + file.getName() + "': " + ex.getMessage());
        }
    }

    public static void mkdir(File file) {
        if (!file.exists() && !file.mkdirs()) {
            throw new IllegalStateException("Could not create directory: " + file.getAbsolutePath());
        }
    }

    public static File loadFile(String name) {
        File dataFolder = SellGUI.getInstance().getDataFolder();
        if (!dataFolder.exists() && !dataFolder.mkdirs()) {
            throw new IllegalStateException("Could not create plugin directory: " + dataFolder.getAbsolutePath());
        }

        File file = new File(dataFolder, name);
        if (!file.exists()) {
            try (InputStream resource = SellGUI.getInstance().getResource(name)) {
                if (resource != null) {
                    Files.copy(resource, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                } else {
                    Files.createFile(file.toPath());
                }
            } catch (IOException ex) {
                throw new IllegalStateException("Could not create plugin file: " + file.getAbsolutePath(), ex);
            }
        }

        return file;
    }
}
