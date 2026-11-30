package peakride.windows

import peakride.windows.engine.WindowsAdaptiveEngine

fun main() {
    val engine = WindowsAdaptiveEngine()
    val decision = engine.decide()
    println("PeakRide Windows — State: ${decision.state}, Bottleneck: ${decision.bottleneck} (confidence ${decision.actions.size} actions)")
}
