<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Registro Usuarios</h1>
<p>En este apartado se registrarán los usuarios</p>
 <form class="user" action="SvUsuarios" method="POST">
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="nombreU"
                                            placeholder="Nombre Usuario">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="password" class="form-control form-control-user" name="contrasenia"
                                            placeholder="Contraseña">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="rol"
                                            placeholder="Rol">
                                    </div>
                                    
                                </div>
                                
                                <button  class="btn btn-primary btn-user btn-block" type="submit">
                                    Crear Usuario
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>

