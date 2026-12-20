//
// © 2024-present https://github.com/cengiz-pz
//

package org.godotengine.plugin.notification;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the repeat-scheduling arithmetic in {@link NotificationSchedulerPlugin}.
 *
 * <p>Repeating notifications are scheduled one exact alarm at a time.
 * {@code calculateNextRepeatTime(scheduledTime, intervalMs, now)} picks the
 * next occurrence on the original schedule: the first time after {@code now}
 * that is a whole number (at least one) of intervals after
 * {@code scheduledTime}.
 */
@DisplayName("NotificationSchedulerPlugin")
class NotificationSchedulerPluginTest {

	private static final long SCHEDULED = 1_000_000_000L;
	private static final long INTERVAL  = 60_000L;

	@Nested
	@DisplayName("calculateNextRepeatTime()")
	class CalculateNextRepeatTime {

		@Test
		@DisplayName("returns one interval later when the occurrence fired on time")
		void firedOnTime() {
			assertEquals(SCHEDULED + INTERVAL,
					NotificationSchedulerPlugin.calculateNextRepeatTime(SCHEDULED, INTERVAL, SCHEDULED));
		}

		@Test
		@DisplayName("does not drift when the occurrence was delivered late")
		void deliveredLate_doesNotDrift() {
			long now = SCHEDULED + 5_000L;
			assertEquals(SCHEDULED + INTERVAL,
					NotificationSchedulerPlugin.calculateNextRepeatTime(SCHEDULED, INTERVAL, now));
		}

		@Test
		@DisplayName("returns one interval later when the occurrence fired early")
		void firedEarly() {
			long now = SCHEDULED - 1_000L;
			assertEquals(SCHEDULED + INTERVAL,
					NotificationSchedulerPlugin.calculateNextRepeatTime(SCHEDULED, INTERVAL, now));
		}

		@Test
		@DisplayName("skips occurrences that were missed and stays on the original schedule")
		void missedOccurrences_skippedAndAligned() {
			long now = SCHEDULED + (3 * INTERVAL) + 10_000L;
			assertEquals(SCHEDULED + (4 * INTERVAL),
					NotificationSchedulerPlugin.calculateNextRepeatTime(SCHEDULED, INTERVAL, now));
		}

		@Test
		@DisplayName("returns a time strictly after now when now is exactly on an occurrence")
		void nowOnOccurrence_returnsFollowingOne() {
			long now = SCHEDULED + (2 * INTERVAL);
			assertEquals(SCHEDULED + (3 * INTERVAL),
					NotificationSchedulerPlugin.calculateNextRepeatTime(SCHEDULED, INTERVAL, now));
		}

		@Test
		@DisplayName("returns -1 when the interval is zero")
		void zeroInterval() {
			assertEquals(-1L, NotificationSchedulerPlugin.calculateNextRepeatTime(SCHEDULED, 0L, SCHEDULED));
		}

		@Test
		@DisplayName("returns -1 when the interval is negative")
		void negativeInterval() {
			assertEquals(-1L, NotificationSchedulerPlugin.calculateNextRepeatTime(SCHEDULED, -INTERVAL, SCHEDULED));
		}
	}
}
