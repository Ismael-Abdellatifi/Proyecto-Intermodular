import { Routes } from '@angular/router';
import { Inicio } from './features/inicio/pages/inicio/inicio';

export const routes: Routes = [
  { path: '', component: Inicio, title: 'Fuchebol Champagne' },
  { path: '**', redirectTo: '' },
];
