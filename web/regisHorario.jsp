<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/header.jsp"%>
<%@include file="componentes/bodyPrimeraParte.jsp"%>


<h1>Registro Horario</h1>
<p>En este apartado se registrarán los horarios</p>
 <form class="user" action="SvHorario" method="POST">
                                <div class="form-group col">
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="horarioI"
                                            placeholder="Horario Inicio">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" name="horarioF"
                                            placeholder="Horario Final">
                                    </div>  
                                </div>
                                
                                <button  class="btn btn-primary btn-user btn-block" type="submit">
                                    Crear Horario
                                </button>
                            </form>
<%@include file="componentes/bodyFinal.jsp"%>
