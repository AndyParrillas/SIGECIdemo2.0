<%@page import="Logica.Turno"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>

<!-- Begin Page Content -->
                <div class="container-fluid">
<!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Citas</h1>
                    <p class="mb-4">DataTables is a third party plugin that is used to generate the demo table below.
                        For more information about DataTables, please visit the </p>



<!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Citas</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Fecha de la Cita</th>
                                            <th>Hora</th>
                                            <th>Tratamiento</th>
                                            <th>Odontologo</th>
                                            <th>Paciente</th>
                                            <th style="width: 210px" >Acción</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>ID</th>
                                            <th>Fecha de la Cita</th>
                                            <th>Hora</th>
                                            <th>Tratamiento</th>
                                            <th>Odontologo</th>
                                            <th>Paciente</th>
                                            <th style="width: 210px" >Acción</th>
                                        </tr>
                                    </tfoot>
                                    <%
                                        List<Turno> listaTurno = (List) request.getSession().getAttribute("listaTurno");
                                    %>
                                    <tbody>
                                        <% for(Turno tur:listaTurno) {
                                            
                                        %>
                                        <tr>
                                            <td id="id_tur<%=tur.getId_turno() %>" ><%=tur.getId_turno() %></td>
                                            <td><%=tur.getFecha_turno_string() %></td>
                                            <td><%=tur.getHora_turno() %></td>
                                            <td><%=tur.getTratamiento() %></td>
                                            <td><%=tur.getOdontologo().getNombre() %></td>
                                            <td><%=tur.getPaciente().getNombre() %></td>
                                            <td style="display: flex; width: 230px;">
                                                <form name="eliminar" action="SvCita" method="POST"><!-- Metodo para llamar al servlet de eliminar usuario  -->
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red; margin-right: 5px;">
                                                        <i class="fa fa-trash-alt"></i> Eliminar
                                                    </button>
                                                    <input type="hidden" name="id" value="<%=tur.getId_turno() %>"><!<!-- manda el codigo al servlet -->
                                                </form>
                                                    <form name="editar" action="SvEditCita" method="GET"><!-- Metodo para llamar al servlet -->
                                                        <button type="submit" class="btn btn-primary btn-user btn-block"; style="margin-left: 5px;">
                                                            <i class="fa fa-pencil-alt"></i> Editar
                                                        </button>
                                                        <input type="hidden" name="id" value="<%=tur.getId_turno() %>"><!<!-- manda a llamar al servlet -->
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