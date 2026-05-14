<%@page import="Logica.Odontologo"%>
<%@page import="Logica.Usuario"%>
<%@page import="Logica.Horario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Editar Odóntologos</h1>
<p>En este apartado usted va a editar los datos del Odóntologo deseado</p>
<% Odontologo odontologo = (Odontologo) request.getSession().getAttribute("editarOdontologo"); %>
<form class="user"  action="SvEditOdonto"  method="POST"  >
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="nombreO"
                                               placeholder="Nombre" value="<%=odontologo.getNombre() %>" required >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="apellidO"
                                               placeholder="Apellido" value="<%=odontologo.getApellido() %>" required >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="dui"
                                               placeholder="DUI" value="<%=odontologo.getDui() %>" required>
                                    </div><!-- Nuevo DUI -->
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="telefono"
                                               placeholder="Telefono" value="<%=odontologo.getTelefono() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="direccion"
                                               placeholder="Dirección" value="<%=odontologo.getDireccion() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">Fecha de Nacimiento: </label>
                                        <input type="date" class="form-control form-control-user" name="fecha_nac"
                                               placeholder="Fecha Nac" value="<%=odontologo.getFecha_nac_format() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="especialidad"
                                               placeholder="Especialidad" value="<%=odontologo.getEspecialidad() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                            List<Horario> listaHorario = (List) request.getSession().getAttribute("listaHorario");
                                        %>
                                        <label for="horario">Elegir Horario: </label>
                         
                                        <select name="horario" class="form-control" value="<%=odontologo.getHorario() %>" required>
                                            <% for(Horario hora:listaHorario){%>
                                                <option value="<%=hora.getId_horario() %>"><%=hora.getHorario_inicio() %>-<%=hora.getHorario_fin() %></option>
                                            <% }%>
                                        </select>
                                    </div>
                                    
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                            List<Usuario> listaUsuario = (List) request.getSession().getAttribute("listaUsuarios");
                                        %>
                                        <label for="usuario">Elegir Usuario: </label>
                                        
                                        <select name="usuario" class="form-control" value="<%=odontologo.getUsuario() %>" required>
                                            <% for(Usuario usu:listaUsuario){%>
                                                <option value="<%=usu.getId_usuario()%>"><%=usu.getNombreU() %></option>
                                            <% }%>
                                        </select>
                                    </div>
                                     <!-- crear usuarios -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Editar Odóntologo
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>
