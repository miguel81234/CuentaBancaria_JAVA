public class CuentaBancaria {
    String titular;
    String numeroCuenta;
    double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void mostrarInfo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Se depositaron $" + cantidad + " en la cuenta de " + titular + 
                             ". Nuevo saldo: $" + saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser mayor a 0.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0) {
            if (saldo >= cantidad) {
                saldo -= cantidad;
                System.out.println("Se retiraron $" + cantidad + " de la cuenta de " + titular + 
                                 ". Nuevo saldo: $" + saldo);
            } else {
                System.out.println("Fondos insuficientes para realizar el retiro.");
            }
        } else {
            System.out.println("La cantidad a retirar debe ser mayor a 0.");
        }
    }

    public void transferir(CuentaBancaria destino, double cantidad) {
        if (cantidad > 0) {
            if (saldo >= cantidad) {
                saldo -= cantidad;
                destino.saldo += cantidad;
                System.out.println("Se transfirieron $" + cantidad + " desde la cuenta de " + 
                                 titular + " a la cuenta de " + destino.titular + 
                                 ". Nuevo saldo de " + titular + ": $" + saldo);
            } else {
                System.out.println("Fondos insuficientes para realizar la transferencia.");
            }
        } else {
            System.out.println("La cantidad a transferir debe ser mayor a 0.");
        }
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Miguel Ortiz", "123456789", 1000.0);
        CuentaBancaria cuenta2 = new CuentaBancaria("Sara ramirez", "987654321", 500.0);

        cuenta1.mostrarInfo();
        System.out.println();
        cuenta2.mostrarInfo();
        System.out.println();
        
        cuenta1.depositar(200.0);
        System.out.println();
        cuenta1.retirar(150.0);
        System.out.println();
        cuenta1.transferir(cuenta2, 300.0);
        System.out.println();
        
        cuenta1.mostrarInfo();
        System.out.println();
        cuenta2.mostrarInfo();
    }
}