package ie.orangep.infinityitems.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class MissingConfigScreen extends Screen {
    private final Screen parent;

    public MissingConfigScreen(Screen parent) {
        super(Text.translatable("config.infinityitems.missing.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 + 20;
        this.addDrawableChild(ButtonWidget.builder(ScreenTexts.BACK, button -> {
                    if (this.client != null) {
                        this.client.setScreen(parent);
                    }
                })
                .position(x, y)
                .size(200, 20)
                .build());
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        this.drawCenteredTextWithShadow(matrices, this.textRenderer,
                Text.translatable("config.infinityitems.missing.title").asOrderedText(),
                this.width / 2, this.height / 2 - 20, 0xFFFFFF);
        this.drawCenteredTextWithShadow(matrices, this.textRenderer,
                Text.translatable("config.infinityitems.missing.body").asOrderedText(),
                this.width / 2, this.height / 2 - 5, 0xAAAAAA);
        super.render(matrices, mouseX, mouseY, delta);
    }
}
