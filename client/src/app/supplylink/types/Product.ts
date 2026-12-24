export class Product {
  constructor(
    public productId: number,
    public warehouseId: string,
    public productName: string,
    public description: string,
    public quantity: number,
    public price: number
  ) {}

  displayInfo(): void {
    console.log(
      `Product ID : ${this.productId}, Warehouse ID : ${this.warehouseId}, Product name : ${this.productName}, Description : ${this.description}, quantity : ${this.quantity}, Price : ${this.price}`
    );
  }
}
