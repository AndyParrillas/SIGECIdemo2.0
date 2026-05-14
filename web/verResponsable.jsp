<%@page import="Logica.Responsable"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<!-- Inicio de la Tabla  -->
                <div class="container-fluid">
<!-- Encabezado de la pagina -->
                    <h1 class="h3 mb-2 text-gray-800">Responsables</h1>
                    <p class="mb-4">Tabla que muestra los datos de los Responsables </p>



<!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Responsables</h6>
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
                                            <th>Parentesco</th>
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
                                            <th>Parentesco</th>
                                            <th style="width: 210px" >Acción</th> 
                                        </tr>
                                    </tfoot>
                                    <tbody>
                                        <% List<Responsable> listaResponsable = (List) request.getSession().getAttribute("listaResponsable"); %>
                                        <tr>
                                            <%for(Responsable resp:listaResponsable){ %>
                                            <td id="id_resp<%=resp.getId() %>" ><%=resp.getId() %></td>
                                            <td><%=resp.getNombre() %></td>
                                            <td><%=resp.getApellido() %></td>
                                            <td><%=resp.getDui() %></td>
                                            <td><%=resp.getTelefono() %></td>
                                            <td><%=resp.getDireccion() %></td>
                                            <td><%=resp.getFecha_nac_string() %></td>
                                            <td><%=resp.getParentesco() %></td>
                                            <td style="display: flex; width: 230px;">
                                                <form name="eliminar" action="SvElimResponsable" method="POST"><!-- Metodo para llamar al servlet de eliminar usuario  -->
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red; margin-right: 5px;">
                                                        <i class="fa fa-trash-alt"></i> Eliminar
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=resp.getId() %>"><!<!-- manda el codigo al servlet -->
                                                </form>
                                                    <form name="editar" action="SvEditResponsable" method="GET"><!-- Metodo para llamar al servlet -->
                                                        <button type="submit" class="btn btn-primary btn-user btn-block"; style="margin-left: 5px;">
                                                            <i class="fa fa-pencil-alt"></i> Editar
                                                        </button>
                                                        <input type="hidden" name="id" value="<%=resp.getId() %>"><!<!-- manda a llamar al servlet -->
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