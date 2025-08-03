import './js/screenshot-detect.js';

console.log('Frontend funcionando');

// Detectar tecla PrintScreen (captura de pantalla)
document.addEventListener('keydown', function (e) {
    if (e.key === 'PrintScreen') {
        // Puedes obtener más datos del usuario aquí si lo deseas
        const event = {
            username: 'usuario-demo', // Cambia esto por el usuario real si tienes login
            userAgent: navigator.userAgent,
            ip: '', // El backend puede obtener la IP
            timestamp: new Date().toISOString()
        };

        fetch('http://localhost:8080/api/screenshots', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(event)
        })
        .then(res => res.json())
        .then(data => {
            console.log('Evento de screenshot enviado:', data);
        })
        .catch(err => {
            console.error('Error enviando evento:', err);
        });
    }
});