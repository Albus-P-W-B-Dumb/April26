package lu.apwbd.april26.utils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class JavaUtil {
    public static boolean isNullOrEmpty(String string) {
        return string == null || string.isEmpty();
    }

    public static double roundDouble(double d) {
        return (double) Math.round(d * 2) / 2.0;
    }

    public static List<String> filter(String[] args, List<String> suggestions) {
        String arg = args[args.length-1].toLowerCase(Locale.ROOT);
        return suggestions.stream()
                .filter(suggestion -> suggestion.toLowerCase(Locale.ROOT).startsWith(arg))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public static void loadFile(File file) throws IOException {
        if (file.exists()) return;
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) parent.mkdirs();
        file.createNewFile();
    }

    public static String getSimpleFormattedTime(long input) {
        if (input < 0) return null;
        long days = input / 86400;
        long hours = (input % 86400) / 3600;
        long minutes = (input % 3600) / 60;
        long seconds = input % 60;

        StringBuilder time = new StringBuilder();
        if (days > 0) time.append("%dd ".formatted(days));
        if (hours > 0) time.append("%dh ".formatted(hours));
        if (minutes > 0) time.append("%dm ".formatted(minutes));
        if (seconds > 0) time.append("%ds".formatted(seconds));

        return time.toString();
    }
}
