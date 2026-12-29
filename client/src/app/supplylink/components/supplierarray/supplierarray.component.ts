import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Supplier } from '../../types/Supplier';

@Component({
  selector: 'app-supplier-array',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './supplierarray.component.html',
  styleUrls: ['./supplierarray.component.css']
})
export class SupplierArrayComponent {
  supplierList: Supplier[] = [];
}
