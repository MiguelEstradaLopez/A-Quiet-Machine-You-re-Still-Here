PlayerEvents.loggedIn(event => {
  const player = event.player;
  const data = player.persistentData;
  const alreadyGiven = data.get('aquietmachine:patchouli_guide_v2_given');

  if (alreadyGiven == null) {
    player.give(Item.of('patchouli:guide_book', {
      'patchouli:book': 'patchouli:survival_guide'
    }));
    data.put('aquietmachine:patchouli_guide_v2_given', true);
    player.tell('Tu guía de supervivencia ha sido añadida a tu inventario.');
  }
});
