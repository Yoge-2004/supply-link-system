import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Warehouse } from '../../types/Warehouse';

@Component({
  selector: 'app-warehousesample',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './warehousesample.component.html',
  styleUrls: ['./warehousesample.component.css']
})
export class WarehouseSampleComponent {
  warehouse: Warehouse | null = null;
}
