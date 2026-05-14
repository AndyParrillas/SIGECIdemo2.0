<%@page import="Logica.Odontologo"%>
<%@page import="Logica.Paciente"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>

<h1>Citas</h1>
<p>En este apartado usted va a crear las citas</p>
<form class="user"  action="SvCreateCita"  method="POST"  >
                                <div class="form-group col">
                                    
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">Fecha de la cita:  </label>
                                        <input type="date" class="form-control form-control-user" name="fechaCita"
                                                required>
                                    </div>
                                   <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="horaCita"
                                               placeholder="Hora de la Cita" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="tratamiento"
                                               placeholder="Tratamiento" required>
                                    </div>
                                    
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                           List<Odontologo> listaOdontologo = (List) request.getSession().getAttribute("listaOdontologo");
                                        %>
                                        <label for="odontologo">Odontologo:</label>
                         
                                        <select name="odontologo" class="form-control" >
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
                         
                                        <select name="paciente" class="form-control" >
                                            <% for(Paciente pac:listaPaciente) {%>
                                                <option value="<%=pac.getId()  %>"><%=pac.getNombre() %> <%=pac.getApellido() %></option>
                                            <% } %>
                                        </select>
                                    </div>
                                        
                                    
                                     <!-- crear Paciente -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Crear Cita
                                </button>
                            </form>

<%@include file="componentes/bodyFinal.jsp"%>