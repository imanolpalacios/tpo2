package abb;

public class Nombre implements Comparable<Nombre> {

    private String valor;

    public Nombre(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public int compareTo(Nombre otro) {
        int minLen = (valor.length() < otro.valor.length()) ? valor.length() : otro.valor.length();
        for (int i = 0; i < minLen; i++) {
            char c1 = valor.charAt(i);
            char c2 = otro.valor.charAt(i);
            if (c1 != c2) {
                return c1 - c2;
            }
        }
        return valor.length() - otro.valor.length();
    }

    @Override
    public String toString() {
        return valor;
    }

    public boolean equals(Nombre otro) {
        if (otro == null) return false;
        if (this == otro) return true;
        if (this.valor == null && otro.valor == null) return true;
        if (this.valor == null || otro.valor == null) return false;
        return this.valor.equals(otro.valor);
    }
}
