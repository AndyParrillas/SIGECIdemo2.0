<%@page import="Logica.Turno"%>
<%@page import="Logica.Turno"%>
<%@page import="Logica.Odontologo"%>
<%@page import="java.util.List"%>
<%@page import="Logica.Paciente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>

<h1>Editar Citas</h1>
<p>En este apartado usted va a editar las citas</p>

<% Turno turno = (Turno) request.getSession().getAttribute("editarTurno"); %>
<form class="user"  action="SvEditCita"  method="POST"  >
                                <div class="form-group col">
                                    
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">Fecha de la cita:  </label>
                                        <input type="date" class="form-control form-control-user" name="fechaCita"
                                               value="<%=turno.getFecha_turno_format() %>" required>
                                    </div>
                                   <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="horaCita"
                                               placeholder="Hora de la Cita" value="<%=turno.getHora_turno() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="tratamiento"
                                               placeholder="Tratamiento" value="<%=turno.getTratamiento() %>" required>
                                    </div>
                                    
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                           List<Odontologo> listaOdontologo = (List) request.getSession().getAttribute("listaOdontologo");
                                        %>
                                        <label for="odontologo">Odontologo:</label>
                         
                                        <select name="odontologo" class="form-control" value="<%=turno.getOdontologo() %>" >
                                            <% for(Odontologo odon:listaOdontologo) {%>
                                                <option value="<%=odon.getId() %>"><%=odon.getNombre() %> <%=odon.getApellido() %></option>
                                            <% } %>
                                        </select>
                                    </div>
                                        <div class="col-sm-6 mb-3">
                                        <% 
                                         List<Paciente> listaPaciente = (List) request.getSession().getAttribute("listaPaciente");  
                                        %>
                                        <label for="paciente">Paciente:</label>
                         
                                        <select name="paciente" class="form-control" value="<%=turno.getPaciente() %>" >
                                            <% for(Paciente pac:listaPaciente) {%>
                                                <option value="<%=pac.getId()  %>"><%=pac.getNombre() %> <%=pac.getApellido() %></option>
                                            <% } %>
                                        </select>
                                    </div>
                                        
                                    
                                     <!-- crear Paciente -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Editar Cita
                                </button>
                            </form>


<%@include file="componentes/bodyFinal.jsp"%>