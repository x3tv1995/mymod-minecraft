package mymod.screen;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import mymod.network.MessagePayload;
import mymod.network.MessageProto;


public class MessageScreen extends Screen {
    private TextFieldWidget textField;

    public MessageScreen() {
        super(Text.literal("Отправляю сообщение"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height / 2 - 20;

        textField = new TextFieldWidget(textRenderer, x, y, 200, 20, Text.empty());
        textField.setMaxLength(256);
        textField.setFocused(true);
        addDrawableChild(textField);

        addDrawableChild(ButtonWidget.builder(Text.literal("Send"), button -> {
            String text = textField.getText().trim();
            System.out.println("[CLIENT] *** Отправлено сообщение: \"" + text + "\"");
            if (!text.isEmpty()) {
                var protoMsg = MessageProto.Message.newBuilder().setText(text).build();
                var payload = new MessagePayload(protoMsg.toByteArray());
                ClientPlayNetworking.send(payload);
                close();
            }else {
                System.out.println("[CLIENT] *** Сообщение пусто!");
            }
        }).position(x, y + 30).size(200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Cancel"), button -> close())
                .position(x, y + 55).size(200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
