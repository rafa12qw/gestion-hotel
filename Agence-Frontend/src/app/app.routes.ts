import { Routes } from '@angular/router';
import { Type } from '@angular/core';

// Lazy-less simple route config referencing the new components
export const routes: Routes = [
	{ path: '', loadComponent: () => import('./components/rooms-list/rooms-list.component').then(m => m.RoomsListComponent) },
	{ path: 'login', loadComponent: () => import('./components/login/login.component').then(m => m.LoginComponent) },
	{ path: 'reservation', loadComponent: () => import('./components/reservation/reservation.component').then(m => m.ReservationComponent) }
];
