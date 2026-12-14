package cat.montilivi.examen.model

import kotlinx.serialization.Serializable

/**
 * Contingut sencer de `res/raw/dades.json`: les tres llistes de la jerarquia.
 *
 * Les relacions entre llistes es fan per id: cada [Facultat] apunta a una [Universitat] i
 * cada [Assignatura] apunta a una [Facultat].
 *
 * @property universitats objectes de nivell 1.
 * @property facultats objectes de nivell 2.
 * @property assignatures objectes de nivell 3.
 */
@Serializable
data class ConjuntDeDades(
    val universitats: List<Universitat>,
    val facultats: List<Facultat>,
    val assignatures: List<Assignatura>,
)
