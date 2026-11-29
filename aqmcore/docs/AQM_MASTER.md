# Documento Maestro — A Quiet Machine (AQM)

> **Modpack:** *A Quiet Machine - You're Still Here* (Minecraft 1.20.1, Forge 47.4.10)  
> **Mod central:** *A Quiet Machine: Core* (`aqmcore`)

---

## 1. Visión creativa y filosofía [CONFIRMADO]

*A Quiet Machine* es un modpack de supervivencia, terror ambiental/psicológico y progresión industrial para Minecraft `1.20.1`.  
En lugar de depender de hordas masivas o *jumpscares* baratos, busca una atmósfera opresiva donde:
- La amenaza principal en el mundo abierto y estructuras son los **zombis y ahogados** (con población controlada para evitar saturación absurda pero manteniendo peligro constante) junto con entidades de terror ambiental (`The Man From The Fog`, `Whispering Spirits`, `DreamShift`, `Door Knocker`).
- El jugador debe gestionar **supervivencia física** (temperatura con `Cold Sweat`, sed con `Thirst Was Taken`, sueño/privación de sueño con `VIVI2-Sleep-Deprived`, estaciones con `Serene Seasons` y ciclo día/noche de 35 minutos con `BetterDays`).
- La **progresión tecnológica e industrial** gira en torno a `Create` (`6.0.8`) y sus múltiples addons (`Create Additions`, `Create Diesel Generators`, `Create Big Cannons`, `Steam & Rails`, `TFMG`, etc.), además de armas de fuego (`Scorched Guns`).

---

## 2. Historia y reconstrucción del proyecto [CONFIRMADO]

1. **Auditorías iniciales del modpack:** Se detectaron problemas graves en la configuración de `InControl`, `BetterDays` y `Serene Seasons` que rompían el ritmo del juego (por ejemplo, `BetterDays` usando `speedMethod = "RATIO"` en lugar de `"MINUTES"`, o `InControl` usando claves inexistentes como `entity`, `minday` y `maxday`).
2. **Corrección de configuraciones base (2026-11-26):**
   - `BetterDays`: ajustado a `speedMethod = "MINUTES"`, `daySpeedMinutes = 20.0`, `nightSpeedMinutes = 15.0` (ciclo completo de 35 minutos reales).
   - `Serene Seasons`: `sub_season_duration = 10` manteniendo `day_duration = 24000` (1 sub-estación ≈ 5h50m reales; 1 estación ≈ 17.5h; 1 año ≈ 70h reales).
   - **InControl:** el archivo vigente contiene 36 reglas, conserva las condiciones de luz por día y mantiene un bloqueo incondicional para minecraft:drowned. La regla de Whispering Spirits aún usa maxcount con perchunk. Véase [VERIFICATION.md](VERIFICATION.md).
3. **Necesidad de AQM Core:** Se comprobó que `InControl` (`perchunk: true`) escala globalmente en lugar de aplicar un límite espacial local por chunk/estructura, y que `KubeJS` (`EntityEvents.spawned`) no expone `MobSpawnType`. Por ello se decidió crear un mod Java propio: **AQM Core (`aqmcore`)**.
4. **Inicialización de AQM Core (2026-11-26):** Creado el proyecto base en `D:\Dev\aqmcore\` y compilado `aqmcore-0.1.0.jar`.

---

## 3. Interacciones clave entre sistemas [CONFIRMADO / AUDITADO]

- **BetterDays + Serene Seasons:** `Serene Seasons` avanza `seasonCycleTicks` usando el delta de `dayTime` (no `gameTime`). Por ello `day_duration` en `seasons.toml` debe permanecer en `24000` mientras `BetterDays` controla la duración real del día/noche.
- **BetterDays + InControl:** `InControl` no usa `worldTime / 24000` para `mindaycount`/`maxdaycount`, sino su contador interno `DataStorage.daycounter` (inicia en `0` en el Día 1 real).
- **InControl + Dangerous Structures 1.1.0:** `Dangerous Structures` (`TickSpawnHandler`) genera mobs usando `MobSpawnType.NATURAL` a través de `ForgeEventFactory.onFinalizeSpawn`. Esto permite que un listener Java en `MobSpawnEvent.FinalizeSpawn` (como el futuro `AQM Ecology`) intercepte también sus spawns.
- **CTOV (ChoiceTheorem's Overhauled Village) + Towns and Towers:** CTOV no tiene variantes de aldeas zombi (`0` variantes). No es posible separar aldeas normales de aldeas zombi únicamente mediante CTOV.

---

## 4. Problemas encontrados y soluciones evaluadas [AUDITADO]

| Problema | Solución evaluada | Estado |
|---|---|---|
| `InControl` ignoraba reglas con `entity`, `minday`, `maxday` | Sustituir por `mob`, `mindaycount`, `maxdaycount` | `IMPLEMENTADO` en `spawn.json` |
| El ajuste perchunk de InControl escala globalmente | Delegar el control espacial de zombis y ahogados a AQM Ecology | Controlador implementado en la Fase 1. Whispering Spirits conserva su regla independiente. |
| `EntityEvents.spawned` en KubeJS no expone `MobSpawnType` | Usar `MobSpawnEvent.FinalizeSpawn` directamente en Java (`aqmcore`) | `AUDITADO` / `DECIDIDO` |
| Conteo en chunks descargados / `SavedData` | Estrategia A: conteo en vivo de entidades cargadas sin `SavedData` | `APROBADO` en `ECOLOGY_SPEC.md` |
| `getEntitiesOfClass(AABB)` incluye entidades cuya hitbox solo roza el AABB | Filtrar adicionalmente por `piece.getBoundingBox().isInside(entity.blockPosition())` | `AUDITADO` / `APROBADO` |


La numeración y el estado de las fases se mantienen en [ROADMAP.md](ROADMAP.md).
