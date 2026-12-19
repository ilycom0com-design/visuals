package com.example.visuals;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ConfigScreen extends Screen {
    private final ModConfig c = ModConfig.I;
    private int index = 0;

    public ConfigScreen() {
        super(new LiteralText("Visuals"));
    }

    private int px() { return width / 2 - 155 + (index % 2) * 160; }
    private int py() { return 40 + (index / 2) * 24; }

    private void slider(String name, float min, float max, Supplier<Float> get, Consumer<Float> set) {
        addButton(new FloatSlider(px(), py(), 150, 20, name, min, max, get, set));
        index++;
    }

    private void toggle(String name, Supplier<Boolean> get, Consumer<Boolean> set) {
        ButtonWidget[] self = new ButtonWidget[1];
        self[0] = new ButtonWidget(px(), py(), 150, 20, label(name, get.get()), b -> {
            set.accept(!get.get());
            self[0].setMessage(label(name, get.get()));
        });
        addButton(self[0]);
        index++;
    }

    private LiteralText label(String name, boolean on) {
        return new LiteralText(name + ": " + (on ? "ВКЛ" : "ВЫКЛ"));
    }

    @Override
    protected void init() {
        index = 0;
        slider("Рука X", -1f, 1f, () -> c.handX, v -> c.handX = v);
        slider("Рука Y", -1f, 1f, () -> c.handY, v -> c.handY = v);
        slider("Рука Z", -1f, 1f, () -> c.handZ, v -> c.handZ = v);
        slider("Размер руки", 0.3f, 2f, () -> c.handScale, v -> c.handScale = v);
        toggle("Своё небо", () -> c.customSky, v -> c.customSky = v);
        slider("Небо R", 0f, 1f, () -> c.skyR, v -> c.skyR = v);
        slider("Небо G", 0f, 1f, () -> c.skyG, v -> c.skyG = v);
        slider("Небо B", 0f, 1f, () -> c.skyB, v -> c.skyB = v);
        toggle("ESP (видимые)", () -> c.esp, v -> c.esp = v);
        slider("ESP R", 0f, 1f, () -> c.espR, v -> c.espR = v);
        slider("ESP G", 0f, 1f, () -> c.espG, v -> c.espG = v);
        slider("ESP B", 0f, 1f, () -> c.espB, v -> c.espB = v);
    }

    @Override
    public void render(MatrixStack m, int mx, int my, float delta) {
        renderBackground(m);
        drawCenteredText(m, textRenderer, title, width / 2, 20, 0xFFFFFF);
        super.render(m, mx, my, delta);
    }

    @Override
    public void removed() {
        c.save();
    }

    private static class FloatSlider extends SliderWidget {
        private final String name;
        private final float min, max;
        private final Consumer<Float> set;

        FloatSlider(int x, int y, int w, int h, String name, float min, float max,
                    Supplier<Float> get, Consumer<Float> set) {
            super(x, y, w, h, LiteralText.EMPTY, (get.get() - min) / (max - min));
            this.name = name;
            this.min = min;
            this.max = max;
            this.set = set;
            updateMessage();
        }

        private float val() { return min + (float) value * (max - min); }

        @Override
        protected void updateMessage() {
            setMessage(new LiteralText(name + ": " + String.format("%.2f", val())));
        }

        @Override
        protected void applyValue() {
            set.accept(val());
        }
    }
}
