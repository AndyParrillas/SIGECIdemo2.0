<%@page import="Logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<!-- Begin Page Content -->
                <div class="container-fluid">

                    <!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Ver Usuarios</h1>
                    <p class="mb-4">Lista completa de los usuarios registrados en el sistema</p>

                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Usuarios</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre de Usuario</th>
                                            <th>Rol</th>
                                            <th style="width: 210px">Acción</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre de Usuario</th>
                                            <th>Rol</th>
                                            <th style="width: 210px">Acción</th>
                                        </tr>
                                    </tfoot>
                                    
                                    <% 
                                        List<Usuario> listaUsuario = (List) request.getSession().getAttribute("listaUsuarios");
                                    %>
                                    <tbody>
                                        <% for(Usuario usu:listaUsuario){%>
                                        <tr>
                                            <td id="id_usu<%=usu.getId_usuario()%>"><%=usu.getId_usuario() %></td>
                                            <td><%=usu.getNombreU() %></td>
                                            <td><%=usu.getRol() %></td>
                                            
                                            
                                            <td style="display: flex; width: 230px;">
                                                <form name="eliminar" action="SvElimUsuario" method="POST"><!-- Metodo para llamar al servlet de eliminar usuario  -->
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red; margin-right: 5px;">
                                                        <i class="fa fa-trash-alt"></i> Eliminar
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=usu.getId_usuario() %>"><!<!-- manda el codigo al servlet -->
                                                </form>
                                                    <form name="editar" action="SvEditUsuarios" method="GET"><!-- Metodo para llamar al servlet -->
                                                        <button type="submit" class="btn btn-primary btn-user btn-block"; style="margin-left: 5px;">
                                                            <i class="fa fa-pencil-alt"></i> Editar
                                                        </button>
                                                        <input type="hidden" name="id" value="<%=usu.getId_usuario() %>"><!<!-- manda a llamar al servlet -->
                                                    </form>
                                                    
                                                    
                                            </td>
                                        </tr>
                                        <% }%>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>

                </div>
                <!-- /.container-fluid -->

            </div>
            <!-- End of Main Content -->

         

<%@include file="componentes/bodyFinal.jsp"%>
