public class CompteBancariBad {
    private String q;
    private String i;
    private double s;

    public CompteBancariBad(String titular, String iban, double saldoInicial) {
        if (titular == null || titular.isBlank()) throw new IllegalArgumentException("El titular és obligatori");
        if (iban == null || iban.isBlank()) throw new IllegalArgumentException("L'IBAN és obligatori");
        if (saldoInicial < 0) throw new IllegalArgumentException("El saldo inicial no pot ser negatiu");
        this.q = titular; this.i = iban; this.s = saldoInicial;
        System.out.println("Titular: " + this.q);
        System.out.println("IBAN: " + this.i);
        System.out.println("Saldo actual: " + this.s);
    }

    public void ingressar(double quantitat) {
        if (quantitat <= 0) throw new IllegalArgumentException("La quantitat ha de ser positiva");
        s += quantitat;
        System.out.println("Ingress: " + quantitat);
        System.out.println("Saldo actual: " + s);
    }

    public void retirar(double quantitat) {
        if (quantitat <= 0) throw new IllegalArgumentException("La quantitat ha de ser positiva");
        if (quantitat > s) throw new IllegalArgumentException("No hi ha prou saldo");
        s -= quantitat;
        System.out.println("Retirada: " + quantitat);
        System.out.println("Saldo actual: " + s);
    }

    public String getTitular() { System.out.println("getTitular: " + q); return q; }
    public String getIban() { System.out.println("getIban: " + i); return i; }
    public double getSaldo() { System.out.println("getSaldo: " + s); System.out.println("Saldo duplicat: " + s); return s; }
}
