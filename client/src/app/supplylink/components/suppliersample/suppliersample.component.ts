import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Supplier } from '../../types/Supplier';

@Component({
  selector: 'app-suppliersample',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './suppliersample.component.html',
  styleUrls: ['./suppliersample.component.css']
})
export class SupplierSampleComponent {
  supplier: Supplier | null = null;
}
