<%@page import="Logica.Horario"%>
<%@page import="Logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Registro de Odóntologos</h1>
<p>En este apartado usted va a registrar los Odóntologos</p>
<form class="user"  action="SvCreateOdonto"  method="POST"  >
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="nombreO"
                                            placeholder="Nombre" >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="apellidO"
                                            placeholder="Apellido">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="dui"
                                               placeholder="DUI" required>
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
                                        <input type="text" class="form-control form-control-user" name="especialidad"
                                               placeholder="Especialidad" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                            List<Horario> listaHorario = (List) request.getSession().getAttribute("listaHorario");
                                        %>
                                        <label for="horario">Elija su Horario: </label>
                         
                                        <select name="horario" class="form-control" required>
                                            <% for(Horario hora:listaHorario){%>
                                                <option value="<%=hora.getId_horario() %>"><%=hora.getHorario_inicio() %>-<%=hora.getHorario_fin() %></option>
                                            <% }%>
                                        </select>
                                    </div>
                                    
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                            List<Usuario> listaUsuario = (List) request.getSession().getAttribute("listaUsuarios");
                                        %>
                                        <label for="usuario">Elija su Usuario: </label>
                                        <select name="usuario" class="form-control" required>
                                            <% for(Usuario usu:listaUsuario){%>
                                                <option value="<%=usu.getId_usuario()%>"><%=usu.getNombreU() %></option>
                                            <% }%>
                                        </select>
                                    </div>
                                     <!-- crear odontologo -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Registrar Nuevo Odóntologo
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>

