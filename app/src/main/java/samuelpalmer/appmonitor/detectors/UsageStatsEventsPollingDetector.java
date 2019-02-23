package samuelpalmer.appmonitor.detectors;

import android.annotation.TargetApi;
import android.app.usage.UsageEvents;
import android.content.Context;
import android.os.Build;

@TargetApi(Build.VERSION_CODES.LOLLIPOP)
public class UsageStatsEventsPollingDetector extends UsageStatsPollingDetector {

    public UsageStatsEventsPollingDetector(Context context, Listener listener) {
        super(context, listener);
    }

    @Override
    protected void pollInternal() {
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

                // TODO: Only consider events that correspond to an activity?

                if (event.getEventType() == UsageEvents.Event.MOVE_TO_FOREGROUND && event.getTimeStamp() > latestEventTime) {
                    latestEventPackage = event.getPackageName();
                    latestEventClassName = event.getClassName();
                    latestEventTime = event.getTimeStamp();
                }
            }

        setTopApp(latestEventPackage, latestEventClassName);
    }

}
