import { Component } from '@angular/core';
import { environment } from '../../../../../environments/environment';

@Component({
  imports: [],
  selector: 'app-inicio',
  styleUrl: './inicio.scss',
  templateUrl: './inicio.html',
})
export class Inicio {
  protected readonly apiUrl = environment.apiUrl;

  protected readonly secciones = [
    { icono: '🏆', titulo: 'Liga española', texto: 'Clasificación, jornadas y resultados.' },
    { icono: '🪙', titulo: 'Apuestas', texto: 'Apuesta monedas virtuales en los partidos.' },
    { icono: '🛍️', titulo: 'Tienda', texto: 'Canjea tus monedas por productos.' },
    { icono: '💬', titulo: 'Comunidad', texto: 'Comenta y sigue a tus equipos.' },
  ];
}
