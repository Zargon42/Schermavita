package dev.riposte.app

import dev.riposte.core.Origin
import dev.riposte.core.Stamp
import dev.riposte.life.Observation
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScreenTimeMergeTest {
    private fun reading(createdAt: String, uncertain: Boolean, value: Double = 120.0) =
        Observation(
            id="usage-screen-2026-12-21",
            metric="screen_time",
            stamp=Stamp(createdAt=createdAt,day="2026-12-21"),
            value=value,
            origin=Origin(source="Android Usage Access",uncertain=uncertain)
        )

    @Test fun completedConfirmedReadingIsNotOverriddenByLaterSync() {
        val existing=reading("2026-12-22T10:00:00Z",uncertain=false)
        val fresh=reading("2026-12-22T11:00:00Z",uncertain=true,value=1.0)
        assertFalse(screenTimeReadingShouldApply(existing,fresh,completedDay=true))
    }

    @Test fun completedPartialReadingCanBeReplacedByConfirmedReading() {
        val existing=reading("2026-12-22T10:00:00Z",uncertain=true,value=1.0)
        val fresh=reading("2026-12-22T11:00:00Z",uncertain=false,value=120.0)
        assertTrue(screenTimeReadingShouldApply(existing,fresh,completedDay=true))
    }

    @Test fun today'sReadingCanStillRefresh() {
        val existing=reading("2026-12-22T10:00:00Z",uncertain=false)
        val fresh=reading("2026-12-22T11:00:00Z",uncertain=false,value=30.0)
        assertTrue(screenTimeReadingShouldApply(existing,fresh,completedDay=false))
    }
}
