import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';
import { BehaviorSubject } from 'rxjs';
import { Client } from '../models/client.model';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private base = 'http://localhost:8084';

  private current = new BehaviorSubject<Client | null>(null);
  currentClient$ = this.current.asObservable();

  constructor(private http: HttpClient) {
    this.initFromStorage();
  }

  login(identifiant: string, password: string): Observable<Client> {
    const params = new HttpParams().set('identifiant', identifiant).set('password', password);
    return this.http.get<Client>(`${this.base}/clients/api/login`, { params }).pipe(
      tap((client) => this.setClient(client))
    );
  }

  setClient(client: Client) {
    this.current.next(client);
    try {
      sessionStorage.setItem('client', JSON.stringify(client));
    } catch (e) {}
  }

  clearClient() {
    this.current.next(null);
    try {
      sessionStorage.removeItem('client');
    } catch (e) {}
  }

  private initFromStorage() {
    try {
      const raw = sessionStorage.getItem('client');
      if (raw) {
        const c = JSON.parse(raw);
        this.current.next(c);
      }
    } catch (e) {
      // ignore
    }
  }
}
