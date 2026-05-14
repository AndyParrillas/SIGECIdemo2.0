<%@page import="Logica.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Editar Usuarios</h1>
<p>En este apartado usted puede modificar los datos del usuario</p>


<% Usuario usu = (Usuario)request.getSession().getAttribute("usuEditar");%>

 <form class="user" action="SvEditUsuarios" method="POST">
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="nombreU" name="nombreU"
                                               placeholder="Nombre Usuario" value="<%=usu.getNombreU() %>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="password" class="form-control form-control-user" id="contrsenia" name="contrasenia"
                                               placeholder="Contraseña" value="<%=usu.getContrasenia() %>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="rol" name="rol"
                                               placeholder="Rol" value="<%=usu.getRol() %>">
                                    </div>
                                    
                                </div>
                                
                                <button  class="btn btn-primary btn-user btn-block" type="submit">
                                    Modificar Usuario
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>

