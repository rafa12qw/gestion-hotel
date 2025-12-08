import { Component, OnInit } from '@angular/core';
import { RouterModule, RouterOutlet, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from './services/auth.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, CommonModule, RouterModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  title = 'Agence-Frontend';
  identifiant: string | null = null;
  constructor(private router: Router, private auth: AuthService) {}

  ngOnInit(): void {
    this.auth.currentClient$.subscribe((c) => {
      this.identifiant = c ? c.identifiant ?? null : null;
    });
  }

  logout() {
    this.auth.clearClient();
    this.identifiant = null;
    this.router.navigate(['/login']);
  }
}
