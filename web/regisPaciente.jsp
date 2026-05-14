<%@page import="Logica.Responsable"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Registro de los Pacientes</h1>
<p>En este apartado usted va a registrar los Pacientes</p>
<form class="user"  action="SvCreatePaciente"  method="POST"  >
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="nombreP"
                                            placeholder="Nombre" required >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="apellidP"
                                            placeholder="Apellido" required >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="dui"
                                               placeholder="DUI">
                                    </div><!-- Nuevo DUI -->
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="telefono"
                                               placeholder="Telefono" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="direccion"
                                               placeholder="Dirección" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">Fecha de Nacimiento: </label>
                                        <input type="date" class="form-control form-control-user" name="fecha_nac"
                                               placeholder="Fecha Nac" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="tipoSangre"
                                               placeholder="Tipo de Sangre" required>
                                    </div>
                                    
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">¿Tiene Seguro Medico?: </label>
                                        <input type="checkbox"  name="seguro" value="true">
                                    </div>
                                   
                                    <div class="col-sm-6 mb-3">
                                       
                                        <label for="responsable">Elija el responsable: (Opcional) </label>
                                           <% 
                                           List<Responsable> listaResponsable = (List) request.getSession().getAttribute("listaResponsable");
                                        %>
                                        <select name="responsable" class="form-control" >
                                            <%for(Responsable resp:listaResponsable) {%>
                                                <option value="<%=resp.getId() %>"><%=resp.getNombre() %></option>
                                            <% } %>
                                        </select>
                                    </div>
                                    
                                     <!-- crear Paciente -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Registrar Nuevo Paciente
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>

