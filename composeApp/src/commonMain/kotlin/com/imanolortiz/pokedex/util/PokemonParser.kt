package com.imanolortiz.pokedex.util

import androidx.compose.ui.graphics.Color
import com.imanolortiz.pokedex.theme.TypeBug
import com.imanolortiz.pokedex.theme.TypeDark
import com.imanolortiz.pokedex.theme.TypeDragon
import com.imanolortiz.pokedex.theme.TypeElectric
import com.imanolortiz.pokedex.theme.TypeFairy
import com.imanolortiz.pokedex.theme.TypeFighting
import com.imanolortiz.pokedex.theme.TypeFire
import com.imanolortiz.pokedex.theme.TypeFlying
import com.imanolortiz.pokedex.theme.TypeGhost
import com.imanolortiz.pokedex.theme.TypeGrass
import com.imanolortiz.pokedex.theme.TypeGround
import com.imanolortiz.pokedex.theme.TypeIce
import com.imanolortiz.pokedex.theme.TypeNormal
import com.imanolortiz.pokedex.theme.TypePoison
import com.imanolortiz.pokedex.theme.TypePsychic
import com.imanolortiz.pokedex.theme.TypeRock
import com.imanolortiz.pokedex.theme.TypeSteel
import com.imanolortiz.pokedex.theme.TypeWater

fun parseTypeToColor(type: String): Color {
    return when(type) {
        "normal" -> TypeNormal
        "fire" -> TypeFire
        "water" -> TypeWater
        "electric" -> TypeElectric
        "grass" -> TypeGrass
        "ice" -> TypeIce
        "fighting" -> TypeFighting
        "poison" -> TypePoison
        "ground" -> TypeGround
        "flying" -> TypeFlying
        "psychic" -> TypePsychic
        "bug" -> TypeBug
        "rock" -> TypeRock
        "ghost" -> TypeGhost
        "dragon" -> TypeDragon
        "dark" -> TypeDark
        "steel" -> TypeSteel
        "fairy" -> TypeFairy
        else -> Color.Black
    }
}