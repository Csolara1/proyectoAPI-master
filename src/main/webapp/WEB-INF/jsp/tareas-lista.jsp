<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ taglib
prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
  <head>
    <title>Lista de Tareas</title>
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
      rel="stylesheet"
    />
  </head>
  <body>
    <div class="container mt-5">
      <h1>Gestión de Tareas</h1>
      <a href="/web/tareas/nueva" class="btn btn-primary mb-3"
        >Crear Nueva Tarea</a
      >

      <table class="table table-bordered">
        <thead>
          <tr>
            <th>ID</th>
            <th>Título</th>
            <th>Descripción</th>
            <th>Fecha Vencimiento</th>
            <th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach items="${listaTareas}" var="tarea">
            <tr>
              <td>${tarea.tareaId}</td>
              <td>${tarea.titulo}</td>
              <td>${tarea.descripcion}</td>
              <td>${tarea.fechaVencimiento}</td>
              <td>
                <a
                  href="/web/tareas/editar/${tarea.tareaId}"
                  class="btn btn-warning btn-sm"
                  >Editar</a
                >

                <a
                  href="/web/tareas/eliminar/${tarea.tareaId}"
                  class="btn btn-danger btn-sm"
                  onclick="return confirm('¿Estás seguro de eliminar esta tarea?');"
                >
                  Eliminar
                </a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </body>
</html>
