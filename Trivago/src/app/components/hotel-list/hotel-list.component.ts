import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AgenceDto, AgencesService } from '../../services/agences.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-hotel-list',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './hotel-list.component.html',
  styleUrl: './hotel-list.component.css'
})
export class HotelListComponent implements OnInit{
  agences: AgenceDto[] = [];
  searchForm: FormGroup;
  loading: boolean = false;

  constructor(private agencesService: AgencesService, private fb: FormBuilder) {
    this.searchForm = this.fb.group({
      ville: ['', Validators.required],
      dateDebut: ['', Validators.required],
      dateFin: ['', Validators.required],
      nbPersonnes: [1, [Validators.required, Validators.min(1)]],
      nbEtoilesMin: [1, [Validators.required, Validators.min(1)]]
    });
  }

  ngOnInit(): void {
  }

  onSubmit(): void {
    if (this.searchForm.invalid) return;

    this.loading = true; // inicio de carga
    this.agences = [];

    this.agencesService.getHotels(
      this.searchForm.value.ville,
      this.searchForm.value.dateDebut,
      this.searchForm.value.dateFin,
      this.searchForm.value.nbPersonnes,
      this.searchForm.value.nbEtoilesMin
    ).subscribe({
      next: (res: AgenceDto[]) => {
        this.agences = res;
        this.loading = false; 
        console.log(res);
      },
      error: (err) => {
        this.loading = false; 
        
        alert(err.message);
        console.error('Erreur lors du chargement des données',err);
      }
    });

}}
