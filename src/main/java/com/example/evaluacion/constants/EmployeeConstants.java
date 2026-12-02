package com.example.evaluacion.constants;

public final class EmployeeConstants {

    public static final String BIRTH_DATE_PATTERN = "dd-MM-yyyy";
    public static final String DEFAULT_TIMEZONE = "America/Mexico_City";

    public static final int MIN_AGE = 18;
    public static final int MAX_AGE = 100;

    public static final String EMPLOYEE_NOT_FOUND_MSG = "Empleado no encontrado con id: %d";
    public static final String EMPTY_BATCH_MSG = "La lista de empleados a registrar no puede estar vacía";
    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";

    private EmployeeConstants() {
        throw new UnsupportedOperationException("Utility class");
    }
}