<%@page import="Logica.Horario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Editar Horario</h1>
<p>En este apartado se editarán los horarios</p>

<%
    Horario editH = (Horario) request.getSession().getAttribute("editarHora");
%>
 <form class="user" action="SvEditHorario" method="POST">
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="horarioI"
                                               placeholder="Horario Inicio" value="<%=editH.getHorario_inicio() %>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="horarioF"
                                               placeholder="Horario Final" value="<%=editH.getHorario_fin() %>">
                                    </div>  
                                </div>
                                
                                <button  class="btn btn-primary btn-user btn-block" type="submit">
                                    Editar Horario
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>
