# Android App Monitor
Compares various techniques to monitor which app the user currently has open

### Results

| Technique                | Reliability | Min API Level | Max API Level | Permissions           | Delivery |                      Quirks                      | Sees dialog-style apps | Detects activities | Restrictions                                                                    |
|--------------------------|-------------|---------------|---------------|-----------------------|----------|:------------------------------------------------:|------------------------|--------------------|---------------------------------------------------------------------------------|
| getRunningTasks()        | ?           | 1             | 20            | Get running tasks     | Polling  |                                                  |                        | Y                  |                                                                                 |
| getRunningAppProcesses() | ?           | 21            | 21            | None                  | Polling  |                                                  |                        | N                  |                                                                                 |
| AccessibilityService     | Good        | 4             | None          | Accessibility service | Callback | Occasionally sees activity switches out-of-order |                        | Y                  | Google cracked down on these but then reconsidered                              |
| queryEvents()            | ?           | 21            | None          | View app usage        | Polling  |                                                  |                        | Y                  | Docs say most recent data will be truncated, but this is not currently the case |
| queryUsageStats()        | ?           | 21            | None          | View app usage        | Polling  |                                                  |                        | N                  |                                                                                 |
| /proc                    | Poor        | ?             | 23            | None                  | Polling  | Can't narrow down to a single app                |                        | N                  |                                                                                 |
