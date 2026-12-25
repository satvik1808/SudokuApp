package com.sudoku.app.game

import android.content.Context

/** Saves the numbers the Statistics screen shows. "Played" counts finished games: won, lost or out of time. */
object StatsStore {
    fun record(context: Context, difficulty: Difficulty, game: GameState) {
        val prefs = context.getSharedPreferences("sudoku_stats", Context.MODE_PRIVATE)
        val name = difficulty.name
        val edit = prefs.edit().putInt("${name}_played", prefs.getInt("${name}_played", 0) + 1)
        if (game.isComplete) {
            edit.putInt("${name}_won", prefs.getInt("${name}_won", 0) + 1)
            val time = game.elapsedSeconds * 1000L
            val best = prefs.getLong("${name}_best", 0L)
            if (best == 0L || time < best) edit.putLong("${name}_best", time)
        }
        edit.apply()
    }
}
