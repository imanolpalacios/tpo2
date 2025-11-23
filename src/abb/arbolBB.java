package abb;

import java.util.Comparator;
import java.lang.reflect.Array;

public class arbolBB<E extends Comparable<E>> implements ABBTDA<E> {

    protected NodoABB<E> raiz;
    protected int size;
    protected Comparator<E> comp;

    private Class<E> tipo;

    public arbolBB(Comparator<E> comp) {
        this.comp = comp;
        this.raiz = null;
        this.size = 0;
        this.tipo = null;
    }
    public arbolBB() { 
        this(new DefaultComparator<E>());
    }

    @Override
    public boolean pertenece(E elemento) {
        return buscarNodo(raiz, elemento) != null;
    }

    private NodoABB<E> buscarNodo(NodoABB<E> n, E e) {
        while (n != null) {
            int c = comp.compare(e, n.getElemento());
            if (c == 0) return n;
            n = (c < 0) ? n.getIzq() : n.getDer();
        }
        return null;
    }

    @Override
    public void insertar(E elemento) {
        if (tipo == null && elemento != null) {
            @SuppressWarnings("unchecked")
            Class<E> c = (Class<E>) elemento.getClass();
            tipo = c;
        }

        if (raiz == null) {
            raiz = new NodoABB<E>(elemento, null);
            size = 1;
            return;
        }
        NodoABB<E> p = null, a = raiz;
        int cmp = 0;
        while (a != null) {
            p = a;
            cmp = comp.compare(elemento, a.getElemento());
            if (cmp == 0) return;
            a = (cmp < 0) ? a.getIzq() : a.getDer();
        }
        NodoABB<E> nuevo = new NodoABB<E>(elemento, p);
        if (cmp < 0) p.setIzq(nuevo); else p.setDer(nuevo);
        size++;
    }

    @Override
    public E eliminar(E elemento) {
        NodoABB<E> n = buscarNodo(raiz, elemento);
        if (n == null) return null;
        E viejo = n.getElemento();
        eliminarNodo(n);
        size--;
        return viejo;
    }

    private void trasplantar(NodoABB<E> u, NodoABB<E> v) {
        if (u.getPadre() == null) {
            raiz = v;
        } else if (u == u.getPadre().getIzq()) {
            u.getPadre().setIzq(v);
        } else {
            u.getPadre().setDer(v);
        }
        if (v != null) v.setPadre(u.getPadre());
    }

    private void eliminarNodo(NodoABB<E> z) {
        if (z.getIzq() == null) {
            trasplantar(z, z.getDer());
        } else if (z.getDer() == null) {
            trasplantar(z, z.getIzq());
        } else {
            NodoABB<E> y = minimoNodo(z.getDer());
            if (y.getPadre() != z) {
                trasplantar(y, y.getDer());
                y.setDer(z.getDer());
                if (y.getDer()!=null) y.getDer().setPadre(y);
            }
            trasplantar(z, y);
            y.setIzq(z.getIzq());
            if (y.getIzq()!=null) y.getIzq().setPadre(y);
        }
    }

    public E[] elementosPre() {
        if (size == 0) return newArray(0);
        E[] out = newArray(size);
        int[] i = new int[]{0};
        preorden(raiz, out, i);
        return out;
        }
    private void preorden(NodoABB<E> n, E[] arr, int[] idx) {
        if (n == null) return;
        arr[idx[0]++] = n.getElemento();
        preorden(n.getIzq(), arr, idx);
        preorden(n.getDer(), arr, idx);
    }

    public E[] elementosIn() {
        if (size == 0) return newArray(0);
        E[] out = newArray(size);
        int[] i = new int[]{0};
        inorden(raiz, out, i);
        return out;
    }
    private void inorden(NodoABB<E> n, E[] arr, int[] idx) {
        if (n == null) return;
        inorden(n.getIzq(), arr, idx);
        arr[idx[0]++] = n.getElemento();
        inorden(n.getDer(), arr, idx);
    }

    public E[] elementosPost() {
        if (size == 0) return newArray(0);
        E[] out = newArray(size);
        int[] i = new int[]{0};
        postorden(raiz, out, i);
        return out;
    }
    private void postorden(NodoABB<E> n, E[] arr, int[] idx) {
        if (n == null) return;
        postorden(n.getIzq(), arr, idx);
        postorden(n.getDer(), arr, idx);
        arr[idx[0]++] = n.getElemento();
    }

    @SuppressWarnings("unchecked")
    private E[] newArray(int len) {
        Class<?> clazz = (tipo != null) ? tipo : Comparable.class;
        return (E[]) Array.newInstance(clazz, len);
    }

    //MIN
    public E min() {
        if (raiz == null) return null;
        return minimoNodo(raiz).getElemento();
    }
    private NodoABB<E> minimoNodo(NodoABB<E> n) {
        while (n.getIzq()!=null) n = n.getIzq();
        return n;
    }

    //Altura
    public int altura() { return altura(raiz); }
    private int altura(NodoABB<E> n) {
        if (n == null) return -1; // árbol vacío -> -1
        int ai = altura(n.getIzq());
        int ad = altura(n.getDer());
        return 1 + (ai > ad ? ai : ad);
    }

    //por nivel
    public String nivelesComoTexto() {
        if (raiz == null) return "[]";
        SimpleQueue q = new SimpleQueue(size + 5);
        StringBuilder sb = new StringBuilder();
        q.add(raiz);
        int nodosNivel = 1;
        int proxNivel = 0;
        while (!q.isEmpty()) {
            NodoABB<E> n = q.remove();
            sb.append(n.getElemento());
            nodosNivel--;
            if (n.getIzq()!=null) { q.add(n.getIzq()); proxNivel++; }
            if (n.getDer()!=null) { q.add(n.getDer()); proxNivel++; }
            if (nodosNivel==0) {
                sb.append('\n');
                nodosNivel = proxNivel;
                proxNivel = 0;
            } else {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
    public void imprimirPorNiveles() {
        System.out.print(nivelesComoTexto());
    }

    // Cola interna basada en arreglo
    private class SimpleQueue {
        NodoABB<E>[] data;
        int ini=0, fin=0;
        @SuppressWarnings("unchecked")
        SimpleQueue(int cap) { data = (NodoABB<E>[]) new NodoABB[cap]; }
        boolean isEmpty() { return ini==fin; }
        void add(NodoABB<E> x) { data[fin++] = x; }
        NodoABB<E> remove() { return data[ini++]; }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(inorderString(raiz));
        return sb.toString();
    }
    private String inorderString(NodoABB<E> n) {
        if (n == null) return "";
        return "(" + inorderString(n.getIzq())
                + (n.getElemento()==null? "" : n.getElemento().toString())
                + inorderString(n.getDer()) + ")";
    }
}
