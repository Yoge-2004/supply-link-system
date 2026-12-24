export class Warehouse {
  constructor(
    public warehouseId: number,
    public supplierId: string,
    public warehouseName: string,
    public location: string,
    public capacity: number
  ) {}

  displayInfo(): void {
    console.log(
      `Warehouse ID : ${this.warehouseId}, Supplier ID : ${this.supplierId}, Warehouse name : ${this.warehouseName}, Location : ${this.location}, Capacity : ${this.capacity}`
    );
  }
}
