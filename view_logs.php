<?php
// Simple log viewer
$logFile = 'notification_logs.txt';

echo "<h2>Notification Logs</h2>";
echo "<style>
    body { font-family: monospace; background: #000; color: #0f0; }
    .log { white-space: pre-wrap; padding: 10px; }
    .error { color: #f00; }
    .success { color: #0f0; }
    .info { color: #0ff; }
</style>";

if (file_exists($logFile)) {
    $logs = file_get_contents($logFile);
    
    // Color code different types of logs
    $logs = preg_replace('/\[(.*?)\].*?ERROR:(.*?)$/m', '<span class="error">[$1] ERROR: $2</span>', $logs);
    $logs = preg_replace('/\[(.*?)\].*?SUCCESS:(.*?)$/m', '<span class="success">[$1] SUCCESS: $2</span>', $logs);
    $logs = preg_replace('/\[(.*?)\].*?Received:(.*?)$/m', '<span class="info">[$1] Received: $2</span>', $logs);
    
    echo "<div class='log'>" . htmlspecialchars($logs) . "</div>";
} else {
    echo "<p>No logs found! Make sure notification_logs.txt file exists.</p>";
}

echo "<br><a href='javascript:location.reload()'>Refresh Logs</a>";
?>
