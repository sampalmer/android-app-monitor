package samuelpalmer.appmonitor.detectors;

import android.content.Context;

abstract class PollingDetector extends Detector {

    private static final int POLL_INTERVAL_MILLIS = 500;

    public PollingDetector(Context context, Listener listener) {
        super(context, listener);
    }

    @Override
    public void start() {
        poll.run();
    }

    @Override
    public void stop() {
        handler.removeCallbacks(poll);
    }

    private final Runnable poll = new Runnable() {
        @Override
        public void run() {
            pollInternal();
            handler.postDelayed(poll, POLL_INTERVAL_MILLIS);
        }
    };

    protected abstract void pollInternal();

}
