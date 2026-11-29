// Penalización de sed para alimentos curados o muy salados en AQM.
// Verifica Thirst Was Taken via dev.ghen.thirst.foundation.common.capability.ModCapabilities.PLAYER_THIRST
// y consume primero la reserva (quenched) antes de restar hidratación principal (thirst).

const ModCapabilities = Java.loadClass('dev.ghen.thirst.foundation.common.capability.ModCapabilities')

const SALTY_FOOD_PENALTIES = {
  // Penalización pequeña (1 punto): cecina, carnes curadas, tocino y jamón ahumado
  'croptopia:beef_jerky': 1,
  'croptopia:pork_jerky': 1,
  'croptopia:cooked_bacon': 1,
  'croptopia:pepperoni': 1,
  'croptopia:sausage': 1,
  'croptopia:blt': 1,
  'croptopia:ham_sandwich': 1,
  'farmersdelight:cooked_bacon': 1,
  'farmersdelight:smoked_ham': 1,
  'farmersdelight:honey_glazed_ham': 1,
  'farmersdelight:bacon_and_eggs': 1,
  'farmersdelight:bacon_sandwich': 1,
  'croptopia_additions:bratwurst': 1,
  'croptopia_additions:hot_dog': 1,
  'croptopia_additions:kraut_dog': 1,
  'croptopia_additions:weiner': 1,

  // Penalización moderada (2 puntos): patatas fritas y snacks/platos muy salados
  'croptopia:potato_chips': 2,
  'croptopia:kale_chips': 2,
  'croptopia:saucy_chips': 2,
  'croptopia:french_fries': 2,
  'croptopia:sweet_potato_fries': 2,
  'croptopia:fish_and_chips': 2,
  'croptopia:popcorn': 2,
  'croptopia:cooked_anchovy': 2,
  'croptopia:anchovy_pizza': 2,
  'croptopia:soy_sauce': 2
}

ItemEvents.foodEaten(event => {
  const player = event.player
  if (!player || player.creative || player.spectator) return

  const itemId = event.item.id
  const penalty = SALTY_FOOD_PENALTIES[itemId]
  if (!penalty) return

  player.getCapability(ModCapabilities.PLAYER_THIRST).ifPresent(cap => {
    let remaining = penalty
    const quenched = cap.getQuenched()
    if (quenched > 0) {
      const drainQuenched = Math.min(quenched, remaining)
      cap.setQuenched(quenched - drainQuenched)
      remaining -= drainQuenched
    }
    if (remaining > 0) {
      cap.setThirst(Math.max(0, cap.getThirst() - remaining))
    }
    cap.updateThirstData(player)
  })
})
