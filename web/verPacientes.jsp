<%@page import="Logica.Paciente"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>
<!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Pacientes</h1>
                    <p class="mb-4">Vistas de los pacientes que estan en el sistema </p>



<!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Pacientes</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre</th>
                                            <th>Apellido</th>
                                            <th>DUI</th>
                                            <th>Telefono</th>
                                            <th>Direccion</th>
                                            <th>Fecha de Nacimiento</th>
                                            <th>Tipo de Sangre</th>
                                            <th>Responsable</th>
                                            <th>Seguro</th>
                                            <th style="width: 210px" >Acción</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>ID</th>
                                            <th>Nombre</th>
                                            <th>Apellido</th>
                                            <th>DUI</th>
                                            <th>Telefono</th>
                                            <th>Direccion</th>
                                            <th>Fecha de Nacimiento</th>
                                            <th>Tipo de Sangre</th>
                                            <th>Responsable</th>
                                            <th>Seguro</th>
                                            <th style="width: 210px" >Acción</th> 
                                        </tr>
                                    </tfoot>
                                    <%
                                            List<Paciente> listaPaciente = (List) request.getSession().getAttribute("listaPaciente");
                                        %>
                                    <tbody>
                                        <% for(Paciente pac:listaPaciente){ %>
                                        <tr>
                                            <td id="id_pac<%=pac.getId() %>"><%=pac.getId() %></td>
                                            <td><%=pac.getNombre() %></td>
                                            <td><%=pac.getApellido() %></td>
                                            <td><%=pac.getDui() %></td>
                                            <td><%=pac.getTelefono() %></td>
                                            <td><%=pac.getDireccion() %></td>
                                            <td><%=pac.getFecha_nac_string() %></td>
                                            <td><%=pac.getTipoSangre() %></td>
                                            <td><%=pac.getResponsable().getNombre() %></td>
                                            <td><%=pac.isSeguro() %></td>
                                            <td style="display: flex; width: 230px;">
                                                <form name="eliminar" action="SvPaciente" method="POST"><!-- Metodo para llamar al servlet de eliminar usuario  -->
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red; margin-right: 5px;">
                                                        <i class="fa fa-trash-alt"></i> Eliminar
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=pac.getId() %>"><!<!-- manda el codigo al servlet -->
                                                </form>
                                                    <form name="editar" action="SvEditPaciente" method="GET"><!-- Metodo para llamar al servlet -->
                                                        <button type="submit" class="btn btn-primary btn-user btn-block"; style="margin-left: 5px;">
                                                            <i class="fa fa-pencil-alt"></i> Editar
                                                        </button>
                                                        <input type="hidden" name="id" value="<%=pac.getId() %>"><!<!-- manda a llamar al servlet -->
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