import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { Supplier } from '../../types/Supplier';

@Component({
  selector: 'app-supplier-array',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './supplierarray.component.html',
  styleUrls: ['./supplierarray.component.css']
})
export class SupplierArrayComponent {
  private readonly allSuppliers: Supplier[] = [
    new Supplier(1, 'Jessica Alba', 'jessica@gmail.com', '7368289682', 'california', 'jessica', 'July@12221', 'USER'),
    new Supplier(2, 'John Wane', 'johnwane@gmail.com', '9876543210', 'texas', 'johnwane', 'July@101', 'USER'),
    new Supplier(3, 'Kristan', 'kristan@gmail.com', '9364812638', 'NYC', 'kristan', 'Julll@101', 'ADMIN')
  ];

  supplierList: Supplier[] = [...this.allSuppliers];

  constructor(private readonly route: ActivatedRoute) {
    this.route.queryParams.subscribe(params => {
      const role = params['role'];
      this.supplierList = role
        ? this.allSuppliers.filter(supplier => supplier.role === role)
        : [...this.allSuppliers];
    });
  }
}
