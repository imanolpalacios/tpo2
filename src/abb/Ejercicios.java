package abb;

public class Ejercicios {
	public static void main(String[] args) {

		arbolBB<Integer> t = new arbolBB<Integer>(new DefaultComparator<Integer>());
		int[] datos = { 8, 3, 10, 1, 6, 14, 4, 7, 13 };
		for (int x : datos) t.insertar(x);

		System.out.println("Inorder como string: " + t);

		// Ej 3
		Integer[] pre = t.elementosPre();
		Integer[] in = t.elementosIn();
		Integer[] post = t.elementosPost();
		System.out.print("Pre: "); imprimir(pre);
		System.out.print("In : "); imprimir(in);
		System.out.print("Post: "); imprimir(post);

		// Ej 4
		System.out.println("MIN: " + t.min());

		// Ej 5
		System.out.println("Por niveles:");
		t.imprimirPorNiveles();

		// Ej 6
		System.out.println("Altura: " + t.altura());

		// Ej 7
		Diccionario<Nombre, Nombre> dic = new Diccionario<Nombre, Nombre>();
		dic.put(new Nombre("A"), new Nombre("Pepe"));
		dic.put(new Nombre("A"), new Nombre("Juan"));
		dic.put(new Nombre("B"), new Nombre("Ana"));

		Nombre[] valoresA = dic.valoresDe(new Nombre("A"));
		System.out.print("Valores de la clave A: "); imprimir(valoresA);
	}

	static <T> void imprimir(T[] arr) {
		if (arr == null) { System.out.println("null"); return; }
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]);
			if (i < arr.length-1) System.out.print(" ");
		}
		System.out.println();
	}
}
