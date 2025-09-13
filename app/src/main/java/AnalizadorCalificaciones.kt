class AnalizadorCalificaciones {
    private val calificaciones = mutableListOf<Float>();

    fun agregarCalificaciones(calificacion : Float){
        calificaciones.add(calificacion);
    }
    fun calcularPromedio(): Float {
        return if (calificaciones.isNotEmpty()){
            calificaciones.sum()/calificaciones.size;
        } else {
            0f;
        }
    }
    fun contarAprobadas(): Int {
        return calificaciones.count{it >= 7};
    }
    fun contarReprobados(): Int {
        return calificaciones.count{it < 7};
    }
    fun obtenerCalificacionMaxima(): Float {
        return if (calificaciones.isNotEmpty()){
            calificaciones.maxOrNull() ?: 0f;
        } else{
            0f;
        }
    }
    fun obtenerCalificacionMinima(): Float {
        return if (calificaciones.isNotEmpty()){
            calificaciones.minOrNull() ?: 0f;
        } else {
            0f;
        }
    }


}