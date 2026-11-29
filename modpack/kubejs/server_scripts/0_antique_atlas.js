// KubeJS recipe for Antique Atlas
ServerEvents.recipes(event => {
  // Ensure any existing recipe is removed (safe):
  event.remove({ output: 'antiqueatlas:empty_antique_atlas' })

  // Add a simple shaped recipe
  event.shaped('antiqueatlas:empty_antique_atlas', [
    ' L ' ,
    'P D',
    ' I '
  ], {
    L: 'minecraft:leather',
    P: 'minecraft:paper',
    D: 'minecraft:ink_sac',
    I: 'minecraft:iron_ingot'
  })
})
