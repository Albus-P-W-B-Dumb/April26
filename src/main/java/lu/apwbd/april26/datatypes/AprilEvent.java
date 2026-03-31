package lu.apwbd.april26.datatypes;

import lu.apwbd.april26.April;

public abstract class AprilEvent {
    private final String configPath;

    public AprilEvent(String configPath) {
        this.configPath = configPath;
    }

    public abstract boolean trigger();

    public String getName() {
        return this.getClass().getSimpleName();
    }

    public boolean isEnabled() {
        return April.config.getBoolean("events." + configPath, true);
    }
}
