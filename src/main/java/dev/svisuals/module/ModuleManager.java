package dev.svisuals.module;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ModuleManager {
    private final List<ClientModule> modules = new ArrayList<>();
    public void registerDefaults() {
        register(new ClientModule("Fullbright","Client brightness adjustment (planned)",ModuleCategory.VISUALS));
        register(new ClientModule("Coordinates","Player coordinates HUD (planned)",ModuleCategory.HUD));
        register(new ClientModule("Keystrokes","Pressed movement keys HUD (planned)",ModuleCategory.HUD));
        register(new ClientModule("FPS","Frame rate display (planned)",ModuleCategory.HUD));
        register(new ClientModule("Sprint","Convenience sprint toggle (planned)",ModuleCategory.PLAYER));
        register(new ClientModule("Crosshair","Custom crosshair renderer (planned)",ModuleCategory.VISUALS));
        register(new ClientModule("Hitbox Training","Practice-only hitbox visualization (planned)",ModuleCategory.PRACTICE));
    }
    public void register(ClientModule module){modules.add(module);}
    public List<ClientModule> all(){return Collections.unmodifiableList(modules);}
    public List<ClientModule> in(ModuleCategory category){return modules.stream().filter(m->m.category()==category).toList();}
}
