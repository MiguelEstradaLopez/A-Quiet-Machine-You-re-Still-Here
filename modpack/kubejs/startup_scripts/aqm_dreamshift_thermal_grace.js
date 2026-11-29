// ForgeEvents listeners belong in startup_scripts so /reload does not register them again.
(() => {
  if (!Platform.isLoaded('dreamshift') || !Platform.isLoaded('cold_sweat')) return;

  var DreamspaceDimensions = Java.loadClass('dev.multision.dreamshift.world.DreamspaceDimensions');
  var ServerPlayer = Java.loadClass('net.minecraft.server.level.ServerPlayer');
  var ForgeRegistries = Java.loadClass('net.minecraftforge.registries.ForgeRegistries');
  var ResourceLocation = Java.loadClass('net.minecraft.resources.ResourceLocation');
  var MobEffectInstance = Java.loadClass('net.minecraft.world.effect.MobEffectInstance');
  var graceId = new ResourceLocation('cold_sweat:grace');

  ForgeEvents.onEvent('net.minecraftforge.event.entity.player.PlayerEvent$PlayerChangedDimensionEvent', event => {
    var player = event.getEntity();
    var destination = event.getTo();
    if (!(player instanceof ServerPlayer) || destination.equals(event.getFrom())
        || !DreamspaceDimensions.isDreamspaceDimension(destination)) {
      return;
    }

    var grace = ForgeRegistries.MOB_EFFECTS.getValue(graceId);
    player.addEffect(new MobEffectInstance(grace, 6000, 0, false, false, true));
  });
})();
