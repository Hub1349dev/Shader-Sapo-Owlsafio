package hub.shadersapo;

import ladysnake.satin.api.event.ShaderEffectRenderCallback;
import ladysnake.satin.api.managed.ManagedShaderEffect;
import ladysnake.satin.api.managed.ShaderEffectManager;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

import java.util.Objects;

@Mod(Shadersapo.MODID)
public class Shadersapo {

    public static final String MODID = "shadersapo";

    private static ManagedShaderEffect sapoShader;

    public Shadersapo() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            initializeClient();
        }
    }

    private void initializeClient() {
        sapoShader = ShaderEffectManager.getInstance()
                .manage(Objects.requireNonNull(ResourceLocation.tryBuild(MODID, "shaders/post/sapo.json")));
        
        MinecraftForge.EVENT_BUS.register(new ClientEventHandler());
    }

    public static class ClientEventHandler {

        @SubscribeEvent
        public void onRenderShaders(ShaderEffectRenderCallback event) {
            if (sapoShader != null) {

                Minecraft client = Minecraft.getInstance();

                if (client.player != null && client.level != null) {

                    sapoShader.render(event.tickDelta);
                }
            }
        }
    }
}