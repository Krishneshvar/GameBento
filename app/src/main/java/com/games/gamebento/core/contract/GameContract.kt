package com.games.gamebento.core.contract

interface GameContract {
    val gameId: String
    val displayName: String
    val supportedOrientations: OrientationMode

    fun initialize(seed: Long, algorithmVersion: Int, initialData: String?)
    fun start()
    fun pause()
    fun resume()
    fun saveState(): SerializedGameState
    fun restoreState(state: SerializedGameState)
    fun destroy()
}
