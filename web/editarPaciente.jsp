<%@page import="Logica.Paciente"%>

<%@page import="Logica.Responsable"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Editar Datos de los Pacientes</h1>
<p>En este apartado usted va a editar datos de los Pacientes</p>
<% Paciente paciente = (Paciente) request.getSession().getAttribute("editarPaciente"); %>
<form class="user"  action="SvEditPaciente"  method="POST"  >
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="nombreP"
                                               placeholder="Nombre" value="<%=paciente.getNombre() %>" required >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="apellidP"
                                               placeholder="Apellido" value="<%=paciente.getApellido() %>" required >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="dui"
                                               placeholder="DUI" value="<%=paciente.getDui() %>">
                                    </div><!-- Nuevo DUI -->
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="telefono"
                                               placeholder="Telefono" value="<%=paciente.getTelefono() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="direccion"
                                               placeholder="Dirección" value="<%=paciente.getDireccion() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">Fecha de Nacimiento: </label>
                                        <input type="date" class="form-control form-control-user" name="fecha_nac"
                                               placeholder="Fecha Nac" value="<%=paciente.getFecha_nac_format() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="tipoSangre"
                                               placeholder="Tipo de Sangre" value="<%=paciente.getTipoSangre() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <label for="seguro">¿Tiene Seguro Medico?: </label>
                                        <input type="checkbox" name="seguro" value="true">
                                    </div>
                                   
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                           List<Responsable> listaResponsable = (List) request.getSession().getAttribute("listaResponsable");
                                        %>
                                        <label for="responsable">Elija el responsable: (Opcional) </label>
                                                <%for(Responsable resp:listaResponsable) {%>
                                        <select name="responsable" class="form-control" value="<%=paciente.getResponsable() %>" >
                                            
                                                <option value="<%=resp.getId() %>"><%=resp.getNombre() %></option>
                                            <% } %>
                                        </select>
                                    </div>
                                    
                                     <!-- crear Paciente -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Editar Paciente
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>
