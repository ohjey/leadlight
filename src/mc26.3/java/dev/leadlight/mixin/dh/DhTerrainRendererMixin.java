package dev.leadlight.mixin.dh;

import dev.leadlight.dh.DhLods;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Puts this engine in front of Distant Horizons' terrain renderer.
 * <p>
 * DH 3.4 asks its render definition for the terrain renderer on every pass, and the definition
 * answers with a singleton of its own, so there is no field to write a substitute into as there was
 * under DH 3.3. The getter is the one place the answer is made, and {@link DhLods#terrainRenderer}
 * decides there whether this engine stands in front of the renderer it was about to return.
 * <p>
 * By name and {@link Pseudo}, as every reach into DH in this engine is: DH is not something to build
 * against, and an instance without it never loads the target.
 */
@Pseudo
@Mixin(targets = "com.seibel.distanthorizons.common.render.blaze.BlazeDhRenderApiDefinition",
		remap = false)
public abstract class DhTerrainRendererMixin {

	@Inject(method = "getTerrainRenderer", require = 0, at = @At("RETURN"), cancellable = true)
	private void leadlight$standInFront(CallbackInfoReturnable<Object> cir) {
		cir.setReturnValue(DhLods.terrainRenderer(cir.getReturnValue()));
	}
}
