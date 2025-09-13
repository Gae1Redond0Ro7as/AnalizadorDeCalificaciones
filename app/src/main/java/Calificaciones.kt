fun main (){
    val c:AnalizadorCalificaciones=AnalizadorCalificaciones();

    for (i in 1..7){
        var calificacionValida:Float?=null;

        while(calificacionValida == null) {
            println("Ingrese la calificacion de la materia ${i}: ");
            val input = readln();
            val calificacion = input?.toFloatOrNull();
            if (calificacion != null && calificacion in 0f..10f) {
                calificacionValida = calificacion;
                c.agregarCalificaciones(calificacion);
            } else {
                println("Dato incorrecto, intentar de nuevo :c");
            }
        }
    }

    println("los resultados son los siguientes: ");
    println("\nPromedio final: ${c.calcularPromedio()}");
    println("\nLa cantidad de aprobados es: ${c.contarAprobadas()}");
    println("\nLa cantidad de reprobados es: ${c.contarReprobados()}");
    println("\nLa calificacion maxima obtenida fue de: ${c.obtenerCalificacionMaxima()}");
    println("\nLa calificacion minima obtenida fue de : ${c.contarReprobados()}");

}