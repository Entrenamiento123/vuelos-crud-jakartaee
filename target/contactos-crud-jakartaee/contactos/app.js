const API_URL = window.location.pathname.includes('/contactos-crud-jakartaee/')
    ? window.location.pathname.split('/contactos-crud-jakartaee/')[0] + '/contactos-crud-jakartaee/api/vuelos'
    : '/api/vuelos';

document.addEventListener('DOMContentLoaded', () => {
    const tablaBody = document.getElementById('tabla-vuelos');

    cargarVuelos();

    async function cargarVuelos() {
        try {
            const respuesta = await fetch(API_URL);
            if (!respuesta.ok) {
                throw new Error('Error al cargar vuelos');
            }
            const vuelos = await respuesta.json();
            pintarTabla(vuelos);
        } catch (error) {
            console.error(error);
            alert('No se pudieron cargar los vuelos');
        }
    }

    function pintarTabla(vuelos) {
        tablaBody.innerHTML = '';
        vuelos.forEach(vuelo => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${vuelo.numeroVuelo}</td>
                <td>${vuelo.compania}</td>
                <td>${vuelo.avion}</td>
                <td>${vuelo.ciudadOrigen}</td>
                <td>${vuelo.aeropuertoOrigen}</td>
                <td>${vuelo.ciudadDestino}</td>
                <td>${vuelo.aeropuertoDestino}</td>
                <td>${vuelo.terminal}</td>
                <td>${vuelo.puerta}</td>
                <td>${vuelo.horaSalida}</td>
                <td>${vuelo.horaLlegada}</td>
            `;
            tablaBody.appendChild(tr);
        });
    }
});