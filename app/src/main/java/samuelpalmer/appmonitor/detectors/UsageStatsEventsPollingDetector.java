package samuelpalmer.appmonitor.detectors;

import android.annotation.TargetApi;
import android.app.usage.UsageEvents;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;

@TargetApi(Build.VERSION_CODES.LOLLIPOP)
public class UsageStatsEventsPollingDetector extends UsageStatsPollingDetector {

    public UsageStatsEventsPollingDetector(Context context, Listener listener) {
        super(context, listener);
    }

    @Override
    protected ComponentName pollInternal() {
        long now = System.currentTimeMillis();

        // TODO: Only look back as far as your last call to this method to save performance
        UsageEvents usageEvents = usageStatsManager.queryEvents(now - 1000 * 10000, now);
        UsageEvents.Event event = new UsageEvents.Event();
        long latestEventTime = -1;
        String latestEventPackage = null;
        String latestEventClassName = null;

        if (usageEvents != null)
            while (usageEvents.hasNextEvent()) {
                // Apparently you need to always loop through all available events to avoid a crash: https://stackoverflow.com/a/50896301/238753
                usageEvents.getNextEvent(event);

                if (event.getEventType() == UsageEvents.Event.MOVE_TO_FOREGROUND && event.getTimeStamp() > latestEventTime) {
                    // It looks safe to assume that MOVE_TO_FOREGROUND is for an activity: https://raw.githubusercontent.com/aosp-mirror/platform_frameworks_base/master/services/core/java/com/android/server/am/ActivityManagerService.java
                    latestEventPackage = event.getPackageName();
                    latestEventClassName = event.getClassName();
                    latestEventTime = event.getTimeStamp();
                }
            }

        if (latestEventPackage == null)
            return null;
        else
            return new ComponentName(latestEventPackage, latestEventClassName == null ? "" : latestEventClassName);
    }

}
