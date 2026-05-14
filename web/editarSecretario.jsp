<%@page import="Logica.Secretario"%>
<%@page import="Logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Registro de los Secretarios</h1>
<p>En este apartado usted va a registrar los Secretarios al sistema</p>
<% Secretario secretario = (Secretario) request.getSession().getAttribute("editarSecre"); %>
<form class="user"  action="SvEditSecretario"  method="POST"  >
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="nombreS"
                                            placeholder="Nombre" required  value="<%=secretario.getNombre() %>" >
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="apellidS"
                                            placeholder="Apellido" required  value="<%=secretario.getApellido() %>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="dui"
                                               placeholder="DUI" required value="<%=secretario.getDui() %>">
                                    </div><!-- Nuevo DUI -->
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="telefono"
                                               placeholder="Telefono" required value="<%=secretario.getTelefono() %>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="direccion"
                                               placeholder="Dirección" required value="<%=secretario.getDireccion() %>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">Fecha de Nacimiento: </label>
                                        <input type="date" class="form-control form-control-user" name="fecha_nac"
                                                required value="<%=secretario.getFecha_nac_format() %>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <% 
                                            List<Usuario> listaUsuario = (List) request.getSession().getAttribute("listaUsuario");
                                        %>
                                        <label for="usuario">Elija su Usuario: </label>
                                        <select name="usuarioS" class="form-control" required value="<%=secretario.getUsuario() %>">
                                            <% for(Usuario usu:listaUsuario){%>
                                                <option value="<%=usu.getId_usuario()%>"><%=usu.getNombreU() %></option>
                                            <% }%>
                                        </select>
                                    </div>
                                        <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="areaT"
                                               placeholder="Area de Trabajo" required value="<%=secretario.getAreaT() %>">
                                    </div>
                                   
                                    
                                    
                                     <!-- crear secretario -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Editar Secretario
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>