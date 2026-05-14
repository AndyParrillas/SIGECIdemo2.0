<%@page import="Logica.Horario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<!-- Begin Page Content -->
                <div class="container-fluid">

                    <!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Ver Horarios</h1>
                    <p class="mb-4">Lista completa de los horarios registrados en el sistema</p>

                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Horarios</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Inicio del Horario</th>
                                            <th>Final del Horario</th>
                                            <th style="width: 210px">Acción</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>ID</th>
                                            <th>Inicio de Horario</th>
                                            <th>Final del Horario</th>
                                            <th style="width: 210px">Acción</th>
                                        </tr>
                                    </tfoot>
                                    
                                    <%
                                        List<Horario> listaHorario = (List) request.getSession().getAttribute("listaHorario");
                                    %>
                                    <tbody>
                                        <% for(Horario hora:listaHorario){ %>
                                        <tr>
                                            <td id="id_hora<%=hora.getId_horario() %>"><%=hora.getId_horario() %></td>
                                            <td><%=hora.getHorario_inicio() %></td>
                                            <td><%=hora.getHorario_fin() %></td>
                                            
                                            
                                            <td style="display: flex; width: 230px;">
                                                <form name="eliminar" action="SvElimHorario" method="POST"><!-- Metodo para llamar al servlet de eliminar usuario  -->
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red; margin-right: 5px;">
                                                        <i class="fa fa-trash-alt"></i> Eliminar
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=hora.getId_horario() %>"><!<!-- manda el codigo al servlet -->
                                                </form>
                                                    <form name="editar" action="SvEditHorario" method="GET"><!-- Metodo para llamar al servlet -->
                                                        <button type="submit" class="btn btn-primary btn-user btn-block"; style="margin-left: 5px;">
                                                            <i class="fa fa-pencil-alt"></i> Editar
                                                        </button>
                                                        <input type="hidden" name="id" value="<%=hora.getId_horario() %>"><!<!-- manda a llamar al servlet -->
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
