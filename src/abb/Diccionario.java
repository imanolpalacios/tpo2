package abb;

public class Diccionario<K extends Comparable<K>, V extends Comparable<V>> {

	private arbolBB<Entry> entradas;

	public Diccionario() {
		entradas = new arbolBB<Entry>(new DefaultComparator<Entry>());
	}

	public void put(K clave, V valor) {
		Entry e = buscarEntrada(clave);
		if (e == null) {
			e = new Entry(clave);
			entradas.insertar(e);
		}
		e.valores.insertar(valor);
	}

	public void remove(K clave, V valor) {
		Entry e = buscarEntrada(clave);
		if (e == null) return;
		e.valores.eliminar(valor);
		if (e.valores.size == 0) {
			entradas.eliminar(e);
		}
	}

	public boolean contiene(K clave, V valor) {
		Entry e = buscarEntrada(clave);
		if (e == null) return false;
		return e.valores.pertenece(valor);
	}

	public V[] valoresDe(K clave) {
		Entry e = buscarEntrada(clave);
		if (e == null) return null;
		return e.valores.elementosIn();
	}

	private Entry buscarEntrada(K clave) {
		Entry busca = new Entry(clave);
		NodoABB<Entry> n = entradas.raiz;
		while (n != null) {
			int c = busca.compareTo(n.getElemento());
			if (c == 0) return n.getElemento();
			n = (c < 0) ? n.getIzq() : n.getDer();
		}
		return null;
	}

	class Entry implements Comparable<Entry> {
		K clave;
		arbolBB<V> valores;
		Entry(K c) {
			this.clave = c;
			this.valores = new arbolBB<V>(new DefaultComparator<V>());
		}
		@Override
		public int compareTo(Entry o) { return this.clave.compareTo(o.clave); }
		@Override
		public String toString() { return clave.toString(); }
	}
}
