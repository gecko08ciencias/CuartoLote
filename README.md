# CuartoLote
# Nombre: Jasso Jiménez Sergio Itan
# Numero de cuenta: 324316348
Cuarto Lote de Ejercicios

231. Power of Two
El programa maneja dos casos base, si n == 1 devuelve true porque 1 es 2⁰, y si n == 0 devuelve false porque 0 no es potencia de 2. Luego, mientras n sea divisible entre 2 (n % 2 == 0), lo divide entre 2 con n = n / 2 y, si en algún momento llega a 1, devuelve true. Si el while termina sin que eso pase devuelve false.
     
234. Palindrome Linked List
El codigo primero recorre la lista con actual empezando en head y guarda todos los valores en una lista valores usando add. Luego usa dos índices, i que empieza en 0 y j que empieza en valores.size() - 1, y mientras i < j compara valores.get(i) con valores.get(j), si en algún momento son distintos devuelve false, y si no, avanza i++ y retrocede j--. Si el ciclo termina sin diferencias devuelve true.
     
242. Valid Anagram
Primero verifica que tengan la misma longitud, si no, devuelve false. Luego crea un arreglo conteo de 26 enteros, uno por cada letra del alfabeto. Recorre ambas cadenas al mismo tiempo con un índice i: para cada letra de s suma 1 en su casilla correspondiente con un switch, y para cada letra de t resta 1 en su casilla con otro switch. Al terminar, si ambas cadenas tienen las mismas letras en las mismas cantidades, todas las casillas deberían quedar en 0. Por eso al final recorre conteo y si alguna casilla no es 0 devuelve false. Si todas son 0, devuelve true.
     
258. Add Digits
Lo que hace el codigo es que Mientras num > 9, toma el último dígito con num % 10 y el resto con num / 10, y los suma para obtener el nuevo num. Cuando el número ya tiene un solo dígito, sale del while y lo devuelve. 
     
263. Ugly Number
Primero descarta los no positivos con if (n <= 0) return false. Luego, en tres while separados, va dividiendo n entre 2, entre 3 y entre 5 mientras sea divisible, eliminando así todos esos factores. La idea es que si al final n queda en 1, entonces solo tenía factores 2, 3 y 5 y es feo, si queda en cualquier otro número, tiene otro factor primo y no lo es.
     
268. Missing Number
El codigo calcula la suma que deberían tener todos los números del 0 al n con la fórmula n * (n + 1) / 2, guardada en sumatoria. Luego recorre nums sumando todos sus elementos en suma. La diferencia entre sumatoria y suma es exactamente el número que falta, que devuelve al final.
Para este me acorde de la formula de la sumatoria y basicamente todo sale de esa formula.
     
278. First Bad Version
Primero define izq = 1 y der = n, y mientras izq < der calcula el punto medio con izq + (der - izq) / 2, que evita desbordamiento frente a (izq + der) / 2. Si isBadVersion(medio) es true, significa que la primera mala está en medio o antes, así que mueve der = medio. Si es false, la primera mala está después, así que mueve izq = medio + 1. Cuando izq == der, ese es el primer bad version y lo devuelve. 
     
283. Move Zeroes
Usa una bandera HuboCambio que empieza en true y un while que se repite mientras haya habido algún intercambio. Dentro, pone HuboCambio = false y recorre el arreglo con i hasta nums.length - 2. Si encuentra un cero seguido de un valor distinto de cero (nums[i] == 0 && nums[i + 1] != 0), los intercambia con una variable auxiliar y marca HuboCambio = true. Así, en cada pasada los ceros van moviendose hacia la derecha hasta que ya no hay más intercambios posibles.

349 Intersección de 2 Arreglos
Usa un arreglo temp de tamaño 1001 para ir guardando los resultados y un índice k que cuenta cuántos lleva. Recorre nums1 con i y, para cada elemento, recorre nums2 con j. Cuando encuentra una coincidencia (nums1[i] == nums2[j]), revisa si ese valor ya está en temp con un for interno sobre m hasta k. Si no está repetido, lo agrega en temp[k] e incrementa k. Después hace break para no seguir buscando el mismo valor en nums2. Al final devuelve Arrays.copyOf(temp, k), que crea un arreglo del tamaño exacto con los valores encontrados. 


387. First Unique Character in a String
Recorre la cadena con i y en cada posición compara s.indexOf(s.charAt(i)) con s.lastIndexOf(s.charAt(i)): si ambas posiciones son iguales, significa que ese carácter aparece una sola vez en toda la cadena, así que devuelve i. Si termina el recorrido sin encontrar ninguno, devuelve -1.
lastIndexof() sirve para buscar la posición de la última aparición de un carácter.
