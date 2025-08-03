document.addEventListener('visibilitychange', function() {
    if (document.visibilityState === 'hidden') {
        // User has switched to another tab or minimized the browser
        logScreenshotEvent();
    }
});

document.addEventListener('keydown', function (e) {
    if (e.key === 'PrintScreen') {
        logScreenshotEvent();
    }
});

function logScreenshotEvent() {
    const screenshotEvent = {
        username: 'usuario-demo',
        timestamp: new Date().toISOString(),
        userAgent: navigator.userAgent,
        ip: ''
    };

    fetch('http://localhost:8080/api/screenshots', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(screenshotEvent),
    })
    .then(response => {
        if (!response.ok) {
            throw new Error('Network response was not ok');
        }
        return response.json();
    })
    .then(data => {
        console.log('Screenshot event logged:', data);
    })
    .catch((error) => {
        console.error('Error logging screenshot event:', error);
    });
}