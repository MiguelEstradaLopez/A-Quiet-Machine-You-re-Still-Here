// A Quiet Machine - Cooldown persistente de Dreamshift
// Primera activación permitida desde el Día 3 (day >= 2)
// Cooldown posterior: 3 días de AQM (3 * 35 min = 126,000 ticks reales)

const DREAMSHIFT_COOLDOWN_TICKS = 126000;
const DREAMSHIFT_MIN_DAY = 2; // 0 = Día 1, 1 = Día 2, 2 = Día 3

ForgeEvents.onEvent('net.minecraftforge.event.entity.EntityTravelToDimensionEvent', event => {
  const entity = event.entity;
  if (!entity || !entity.player) return;

  const targetDim = event.dimension.location().toString();
  if (!targetDim.startsWith('dreamshift:')) return;

  const server = entity.server;
  if (!server) return;

  const overworld = server.overworld();
  const currentDay = Math.floor(overworld.dayTime / 24000);

  if (currentDay < DREAMSHIFT_MIN_DAY) {
    event.setCanceled(true);
    return;
  }

  const pData = server.persistentData;
  if (!pData.contains('aqm_dreamshift_cooldowns')) {
    pData.put('aqm_dreamshift_cooldowns', {});
  }
  const cooldowns = pData.getCompound('aqm_dreamshift_cooldowns');
  const uuid = entity.uuid.toString();
  const now = overworld.gameTime;

  if (cooldowns.contains(uuid)) {
    const lastEntry = cooldowns.getLong(uuid);
    if ((now - lastEntry) < DREAMSHIFT_COOLDOWN_TICKS) {
      event.setCanceled(true);
      return;
    }
  }

  cooldowns.putLong(uuid, now);
  pData.put('aqm_dreamshift_cooldowns', cooldowns);
});
