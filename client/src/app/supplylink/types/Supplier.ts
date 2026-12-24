export class Supplier {
  constructor(
    public supplierId: number,
    public supplierName: string,
    public email: string,
    public phone: string,
    public address: string,
    public username: string,
    public password: string,
    public role: string
  ) {}

  displayInfo(): void {
    console.log(
      `Supplier ID : ${this.supplierId}, Supplier name : ${this.supplierName}, email : ${this.email}, phone : ${this.phone}, address : ${this.address}, username : ${this.username}, role : ${this.role}`
    );
  }
}
