<p align='center'> <img src="https://capsule-render.vercel.app/api?type=waving&height=200&color=80354A&text=Sistema%20de%20Gestion%20de%20Cafetera&fontColor=FFFFFF&fontSize=50&fontAlignY=38" /> </p>

---

Crear una `Clase Cafetera` con atributos como `nivel del agua` (en ml), `gramos de café` (qué tan fuerte será), y `estado de la cafetera` (encidida, apagada). Solo la cafetera conoce los valores en ml del agua porque es tan vieja que tiene las mediciones borradas y los gramos de café porque se sirve al tanteo. (Encapsulamiento)

Debe aplicar los constructores necesarios para cuando la cafetera sea nueva o reprogramada el cual inicializa los niveles de agua con un valor predeterminado y otro que permita especificar el nivel inicial de agua ya que le pudo haber sobrado después de uso.

---

La cafetera puede hacer café de diferentes formas:
- `hacerCafe()`: Prepara un café estándar. Por defecto se prepara con 18g de café.
- `hacerCafe(int gramosCafe)`: Prepara un café con la cantidad de gramos de café deseada.
- `hacerCafe(String tipoVaso)`: Prepara un café ajustándose a un tipo de vaso especial (“Americano”: 18g cafe, “ColdBrew” 25g cafe, “Expresso”: 30g cafe).
- `calcularPrecio()`: La máquina permite calcular el precio del café según los gramos de café usados. Cada
  gramo de café cuesta 400 COP.

---

Solicite por teclado la opción de un menú que presente: `Café estándar`, `Escoger la intensidad`, `Escoger el tipo de Vaso` y solicite los datos necesarios.

Al final el sistema debe `mostrar el precio`.