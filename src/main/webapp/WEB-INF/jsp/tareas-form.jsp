<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Nueva Tarea</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <h2>Crear Nueva Tarea</h2>
    
    <form action="/web/tareas/guardar" method="post">
        
        <input type="hidden" name="tareaId" value="${tarea.tareaId}">

        <div class="mb-3">
            <label>Título:</label>
            <input type="text" name="titulo" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Descripción:</label>
            <input type="text" name="descripcion" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Fecha Vencimiento (YYYY-MM-DD):</label>
            <input type="date" name="fechaVencimiento" class="form-control">
        </div>

        <input type="hidden" name="proyectoId" value="1">
        <input type="hidden" name="estadoId" value="1">
        <input type="hidden" name="asignadoA" value="1">

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="/web/tareas" class="btn btn-secondary">Cancelar</a>
    </form>
</div>
</body>
</html>