<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="app.modelos.Categoria" %>
<%@ page import="app.modelos.Tarea" %>
<!DOCTYPE html>
<html lang="es-PE">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>TAREAS | EAZY LIST</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.5/dist/css/bootstrap.min.css" rel="stylesheet" />
  <style>
    :root {
      --naranja-suave: #f4a261;
      --beige-fondo: #fef6e4;
      --texto-oscuro: #3e2723;
      --naranja-oscuro: #e76f51;
    }
    body {
      background: linear-gradient(to bottom, #fef6e4, #fbead3);
      font-family: 'Segoe UI', sans-serif;
      color: var(--texto-oscuro);
      display: flex;
      flex-direction: column;
      min-height: 100vh;
    }
    header {
      background-color: var(--naranja-suave);
      color: white;
      padding: 20px 40px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      flex-wrap: wrap;
      box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    }
    .nav-link, .dropdown-toggle {
      color: white !important;
      font-weight: 600;
    }
    .dropdown-menu {
      background-color: #ffe0b2;
      border-radius: 12px;
      border: none;
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    }
    main {
      flex: 1;
      padding: 40px 20px;
      max-width: 960px;
      margin: 0 auto;
    }
    .card {
      border-radius: 15px;
      border: none;
      overflow: hidden;
    }
    .card-header {
      background-color: var(--naranja-suave);
      color: white;
      font-size: 1.1rem;
      font-weight: bold;
    }
    .form-label {
      font-weight: 600;
    }
    .form-select, .form-control {
      border-radius: 10px;
      font-size: 1.1rem;
      color: var(--texto-oscuro);
    }
    .form-select option[disabled] {
      color: #888;
    }
    .btn-success {
      background-color: var(--naranja-oscuro);
      border-color: var(--naranja-oscuro);
      font-weight: 600;
      transition: background-color 0.3s ease;
    }
    .btn-success:hover {
      background-color: #d65a3f;
      border-color: #d65a3f;
    }
    .card-title {
      font-size: 1.1rem;
      color: var(--texto-oscuro);
      font-weight: 600;
    }
    .badge {
      font-size: 0.85rem;
      padding: 0.4em 0.6em;
      border-radius: 8px;
    }
    footer {
      background-color: var(--naranja-suave);
      color: white;
      text-align: center;
      padding: 15px 0;
      font-weight: 500;
      margin-top: auto;
      box-shadow: 0 -2px 6px rgba(0, 0, 0, 0.1);
    }
  </style>
</head>
<body>
<header>
  <h5>Gestor de Tareas</h5>
  <nav class="navbar navbar-expand-lg">
    <div class="container-fluid">
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav">
          <li class="nav-item"><a class="nav-link" href="inicio">Inicio</a></li>
          <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">Tarea</a>
            <ul class="dropdown-menu">
              <li><a href="buscar" class="dropdown-item">Buscar</a></li>
              <li><a href="registrar" class="dropdown-item">Registrar</a></li>
            </ul>
          </li>
        </ul>
      </div>
    </div>
  </nav>
</header>
<main>
  <div class="card mb-4 shadow-sm">
    <div class="card-header">Buscar tareas por categoría</div>
    <div class="card-body">
      <form class="row g-3" action="buscar" method="post">
        <div class="col-md-6">
          <label for="categoria" class="form-label fs-5 text-dark">Categoría</label>
          <select name="cmbCategoria" id="categoria" class="form-select fs-5 text-muted">
            <option selected disabled>Selecciona una categoría</option>
            <%
              List<Categoria> listaCategorias = (List<Categoria>) request.getAttribute("atrListaCategorias");
              for (Categoria c : listaCategorias) {
            %>
            <option value="<%= c.getId() %>"><%= c.getNombre() %></option>
            <% } %>
          </select>
        </div>
        <div class="col-md-6 d-flex align-items-end">
          <button type="submit" class="btn btn-success w-100 rounded-pill">Buscar</button>
        </div>
      </form>
    </div>
  </div>

  <%
    if (request.getAttribute("atrListaTareas") != null) {
      List<Tarea> tareas = (List<Tarea>) request.getAttribute("atrListaTareas");
  %>
  <div class="row g-3">
    <% for (Tarea t : tareas) { %>
      <div class="col-md-6">
        <div class="card h-100 shadow-sm border-0 rounded-4">
          <div class="card-body">
            <h5 class="card-title mb-2"><%= t.getDescripcion() %></h5>
            <p class="mb-1"><strong>Prioridad:</strong> <span class="badge bg-warning text-dark"><%= t.getPrioridad() %></span></p>
            <p class="mb-1"><strong>Estado:</strong> <span class="badge bg-info text-dark"><%= t.getEstado() %></span></p>
            <p class="mb-2"><strong>Fecha límite:</strong> <%= t.getFecha_Limite() %></p>
            <div class="d-flex justify-content-end gap-2">
              <a href="detalle?id=<%= t.getId() %>" class="btn btn-sm btn-outline-info">Ver</a>
              <form action="detalle" method="post" style="display:inline;">
                <input type="hidden" name="accion" value="editar">
                <button type="submit" class="btn btn-sm btn-outline-primary">Editar</button>
              </form>
              <form action="detalle" method="post" style="display:inline;">
                <input type="hidden" name="accion" value="eliminar">
                <button type="submit" class="btn btn-sm btn-outline-danger">Eliminar</button>
              </form>
            </div>
          </div>
        </div>
      </div>
    <% } %>
  </div>
  <% } %>

</main>
<footer>
  &copy; 2025 Creado por POR EL MAS GUAPO JLEE
</footer>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.5/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

