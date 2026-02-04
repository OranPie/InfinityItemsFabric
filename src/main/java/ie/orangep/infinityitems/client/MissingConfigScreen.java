package ie.orangep.infinityitems.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ScreenTexts;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableText;

public class MissingConfigScreen extends Screen {
    private final Screen parent;

    public MissingConfigScreen(Screen parent) {
        super(new TranslatableText("config.infinityitems.missing.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 + 20;
        this.addDrawableChild(new ButtonWidget(x, y, 200, 20, ScreenTexts.BACK, button -> {
            if (this.client != null) {
                this.client.setScreen(parent);
            }
        }));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        drawCenteredText(matrices, this.textRenderer, new TranslatableText("config.infinityitems.missing.title"),
                this.width / 2, this.height / 2 - 20, 0xFFFFFF);
        drawCenteredText(matrices, this.textRenderer, new TranslatableText("config.infinityitems.missing.body"),
                this.width / 2, this.height / 2 - 5, 0xAAAAAA);
        super.render(matrices, mouseX, mouseY, delta);
    }
}
