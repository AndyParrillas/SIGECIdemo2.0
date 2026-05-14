<%@page import="Logica.Odontologo"%>
<%@page import="java.util.List"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>

<!-- Begin Page Content -->
                <div class="container-fluid">
<!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Odontologos</h1>
                    <p class="mb-4">Apartado para ver los odontologos que estan en el sistema </p>



<!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Odontologos</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre</th>
                                            <th>Apellido</th>
                                            <th>Dui</th>
                                            <th>Telefono</th>
                                            <th>Direccion</th>
                                            <th>Fecha de Nacimiento</th>
                                            <th>Especialidad</th>
                                            <th>Horario</th>
                                            <th>Usuario</th>
                                            <th style="width: 210px" >Acción</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre</th>
                                            <th>Apellido</th>
                                            <th>Dui</th>
                                            <th>Telefono</th>
                                            <th>Direccion</th>
                                            <th>Fecha de Nacimiento</th>
                                            <th>Especialidad</th>
                                            <th>Horario</th>
                                            <th>Usuario</th>
                                            <th style="width: 210px" >Acción</th>
                                        </tr>
                                    </tfoot>
                                    <tbody>
                                     <%
                                         List<Odontologo> listaOdontologo = (List) request.getSession().getAttribute("listaOdontologo");
                                     %>   
                                     <tr>
                                         <% for (Odontologo odo:listaOdontologo) {  %>
                                         <th id="id_odo<%=odo.getId() %>" ><%=odo.getId() %></th>
                                            <td><%=odo.getNombre() %></td>
                                            <td><%=odo.getApellido() %></td>
                                            <td><%=odo.getDui() %></td>
                                            <td><%=odo.getTelefono() %></td>
                                            <td><%=odo.getDireccion() %></td>
                                            <td><%=odo.getFecha_nac_string() %></td>
                                            <td><%=odo.getEspecialidad() %></td>
                                            <td><%=odo.getHorario().getHorario_inicio() %>-<%=odo.getHorario().getHorario_fin() %></td>
                                            <td><%=odo.getUsuario().getNombreU() %></td>
                                            <td style="display: flex; width: 230px;">
                                                <form name="eliminar" action="SvOdontologo" method="POST"><!-- Metodo para llamar al servlet de eliminar usuario  -->
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red; margin-right: 5px;">
                                                        <i class="fa fa-trash-alt"></i> Eliminar
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=odo.getId() %>"><!<!-- manda el codigo al servlet -->
                                                </form>
                                                    <form name="editar" action="SvEditOdonto" method="GET"><!-- Metodo para llamar al servlet -->
                                                        <button type="submit" class="btn btn-primary btn-user btn-block"; style="margin-left: 5px;">
                                                            <i class="fa fa-pencil-alt"></i> Editar
                                                        </button>
                                                        <input type="hidden" name="id" value="<%=odo.getId() %>"><!<!-- manda a llamar al servlet -->
                                                    </form> 
                                            
                                            
                                        </tr>
                                        <% } %>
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
