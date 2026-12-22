package dev.riposte.app

import dev.riposte.life.Observation

fun screenTimeReadingShouldApply(existing: Observation?, fresh: Observation, completedDay: Boolean): Boolean {
    if (completedDay && existing != null && !existing.origin.uncertain) return false
    if (existing == null) return true
    if (!existing.origin.uncertain && fresh.origin.uncertain) return false
    return existing.stamp.createdAt <= fresh.stamp.createdAt
}
