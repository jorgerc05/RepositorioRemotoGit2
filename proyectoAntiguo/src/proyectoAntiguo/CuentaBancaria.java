package proyectoAntiguo;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class CuentaBancaria {

	private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
        registrarTransaccion("Cuenta creada con saldo inicial: $" + saldoInicial);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) throws Exception {
        validarMonto(monto);
        saldo += monto;
        registrarTransaccion("Depósito: $" + monto);
    }

    public void retirar(double monto) throws Exception {
        validarMonto(monto);
        if (monto > saldo) {
            throw new Exception("Fondos insuficientes.");
        }
        saldo -= monto;
        registrarTransaccion("Retiro: $" + monto);
    }

    private void validarMonto(double monto) throws Exception {
        if (monto <= 0) {
            throw new Exception("El monto debe ser mayor a 0.");
        }
    }

    private void registrarTransaccion(String mensaje) {
        try (FileWriter writer = new FileWriter("transacciones.txt", true)) {
            writer.write(LocalDateTime.now() + " - " + mensaje + "\n");
        } catch (IOException e) {
            System.out.println("Error al registrar transacción.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("\nTitular: " + titular);
        System.out.println("Saldo actual: $" + saldo);
    }
	
}
