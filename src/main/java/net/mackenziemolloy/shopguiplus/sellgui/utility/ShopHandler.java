package net.mackenziemolloy.shopguiplus.sellgui.utility;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import org.bukkit.plugin.java.JavaPlugin;

import net.brcdev.shopgui.economy.EconomyType;
import net.mackenziemolloy.shopguiplus.sellgui.SellGUI;
import org.jetbrains.annotations.NotNull;

public class ShopHandler {

    @NotNull
    public static String getFormattedPrice(Double priceToFormat, EconomyType economyType) {
        if (priceToFormat == null || !Double.isFinite(priceToFormat)) {
            return "0";
        }

        SellGUI plugin = JavaPlugin.getPlugin(SellGUI.class);
        CommentedConfiguration configuration = plugin.getConfiguration();

        BigDecimal price = BigDecimal.valueOf(priceToFormat);
        if (configuration.getBoolean("options.rounded_pricing", false)) {
            price = price.setScale(2, RoundingMode.HALF_UP);
        }

        if (configuration.getBoolean("options.remove_trailing_zeros", true)) {
            price = price.stripTrailingZeros();
        }

        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.US);
        DecimalFormat format = new DecimalFormat("#,##0.################", symbols);
        format.setRoundingMode(RoundingMode.HALF_UP);
        return format.format(price);
    }
}
