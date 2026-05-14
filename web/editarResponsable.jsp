<%@page import="Logica.Responsable"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Editar Responsables</h1>
<p>En este apartado usted va a Editar los registros de los Responsables de los Pacientes</p>

<% Responsable responsable = (Responsable) request.getSession().getAttribute("editarResponsable");%>

<form class="user"  action="SvEditResponsable"  method="POST"  >
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="nombreR"
                                               placeholder="Nombre" value="<%=responsable.getNombre() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="apellidR"
                                               placeholder="Apellido" value="<%=responsable.getApellido() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="dui"
                                               placeholder="DUI" value="<%=responsable.getDui() %>" required>
                                    </div><!-- Nuevo DUI -->
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="telefono"
                                               placeholder="Telefono" value="<%=responsable.getTelefono() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="direccion"
                                               placeholder="Dirección" value="<%=responsable.getDireccion() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <label for="fecha">Fecha de Nacimiento: </label>
                                        <input type="date" class="form-control form-control-user" name="fecha_nac"
                                               placeholder="Fecha Nac" value="<%=responsable.getFecha_nac_format() %>" required>
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="parentesco"
                                               placeholder="Parentesco"  value="<%=responsable.getParentesco() %>" required>
                                    </div>
                                   
                                    
                                    
                                     <!-- crear resposanble -->
                                </div>
                                
                                <button type="submit" class="btn btn-primary btn-user btn-block">
                                    Editar Responsable
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>

