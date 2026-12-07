package dev.phantom.visuals.module;

import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_310;
import net.minecraft.class_746;

/** Максимальная яркость везде (клиентский эффект ночного зрения, без сервера). */
public class Fullbright extends Feature {
    public Fullbright() {
        super("Fullbright", "Everything is fully lit, even in caves and at night", Category.VISUALS, false);
    }

    @Override
    public void onTick(class_310 mc) {
        class_746 p = mc.field_1724;
        if (p == null) return;
        if (!p.method_6059(class_1294.field_5925)) {
            p.method_6092(new class_1293(class_1294.field_5925, 100000, 0, false, false));
        }
    }

    @Override
    public void onDisable() {
        class_746 p = class_310.method_1551().field_1724;
        if (p != null) p.method_6016(class_1294.field_5925);
    }
}
