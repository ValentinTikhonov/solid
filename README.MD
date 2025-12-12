* S - Single responsibility 

Una clase = una tarea

![img.png](img.png)

Quitamos de la clase "Class" métodos de print y log y creamos unas entidades 
independientes

![img_1.png](img_1.png)


* O - Open / Closed

Abierto para añadir nuevas funcionalidades 
Cerrado para la modificación
(porque está testeado y funciona y habría que hacer 
los tests de regresión)

* L - Liskov Substitution Principles
    (principio de sustitución de Barbara Liskov)

Todas las entidades que utilicen tipo parental, tienen que funcionar y con las clases hijas
y la lógica no tiene que romperse
(Clase que hereda tiene que aportar y no substituir la funcionalidad)

![img_2.png](img_2.png)

En la imagen se muestra cómo se rompe el principio de, porque la 
clase de MobileDeveloper no tiene la función writeCode()

* I - interface segregation principle

Partir las interfaces grandes en unas más pequeñas especializadas

No se puede obligar al cliente realizar una interfaz que no usa

![img_3.png](img_3.png)

Las entidades no tienen que depender de los métodos que no se usan


* D - Dependency inversion principle

Modulos de alto nivel no pueden depender de los módulos de nivel más bajo,
todos ellos tienen que depender de las abstracciones. A su vez las abstracciones no tienen que depender de los detalles,
sino que los de detalles tienen que ser dependientes de las abstracciones