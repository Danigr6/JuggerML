# Ficha de planificación del sprint 1

**Proyecto Intermodular (0492) — 2º DAM · Sesión 9 · Práctica 3.3**

**Equipo:** JuggerML (Abel Jaén Mora, Daniel García Rodríguez)
**Fecha:** 10/12/2026

## 1. Datos del sprint

| Campo | Respuesta |
|---|---|
| Fechas del sprint (inicio – fin) | 11/01/2027 – 22/01/2027 |
| Plataforma y enlace al tablero Kanban | GitHub Projects — _https://github.com/users/Danigr6/projects/1/views/1_ |
| Scrum Master durante este sprint | Daniel García Rodríguez |
| Objetivo del sprint (una frase) | Dejar configurados el entorno de desarrollo y Firebase y que el usuario pueda registrarse, iniciar sesión y cerrarla en la aplicación. |

## 2. Capacidad del equipo

| Persona | Horas disponibles en el sprint | Observaciones (exámenes, entregas, ausencias) |
|---|---|---|
| Abel Jaén Mora | 20 h | Exámenes y entregas de otros módulos |
| Daniel García Rodríguez | 20 h | Exámenes y entregas de otros módulos |
| **Total** | **40 h** | |
| **Margen de imprevistos (20 %)** | **8 h** | |
| **Capacidad real del sprint** | **32 h** | |

## 3. Historias seleccionadas para el sprint

| ID | Historia | Puntos | Tareas creadas en la plataforma | Horas estimadas | Responsable(s) |
|---|---|---|---|---|---|
| — | Configuración del proyecto (tarea transversal) | — | T01 Configurar repositorio y entorno de desarrollo · T02 Configurar Firebase (Firestore y Authentication) · T03 Modelo de datos en Firestore y capa de datos | 13 h | Daniel |
| HU-02 | Inicio y cierre de sesión | 2 | T06 Login con validaciones y cierre de sesión | 4 h | Abel |
| HU-01 | Registro de cuenta | 2 | T04 Registro con fecha de nacimiento y control de errores · T05 Registro con Google y alta del usuario en Firestore | 9 h | Abel |
| **Total** | | **4** | | **26 h** | |

**¿Cabe el total de horas en la capacidad real del sprint? Si no cabe, ¿qué se ha dejado fuera?**

Sí, las 26 h caben en la capacidad real de 32 h (13 h cada uno, por debajo de sus 20 h). Por los exámenes no caben todas las tareas previstas para estas dos semanas en la planificación. Las historias HU-03, HU-04 y HU-05 pasan al sprint 2, porque la siguiente (HU-03, 12 h) ya no cabría en las 6 h que quedan.

## 4. Captura del tablero al inicio del sprint

![Tablero Kanban al inicio del sprint 1](tablero_sprint1.png)

## 5. Registro de riesgos (primera versión)

| Riesgo | Probabilidad (baja / media / alta) | Impacto (bajo / medio / alto) | Medida preventiva | Plan de contingencia |
|---|---|---|---|---|
| Los exámenes reducen todavía más las horas disponibles | Alta | Alto | Reservar el 20 % de margen y trabajar con tareas pequeñas (de 3 a 5 h) | Pasar el registro con Google (T05) al sprint 2 y mantener la configuración, el registro con correo y el login |
| Problemas al configurar Firebase por ser la primera vez que lo usamos | Media | Medio | Seguir la documentación oficial de Firebase para Android paso a paso | Pedir ayuda a la profesora y, si no se resuelve, dejar el registro con Google para más adelante |
| Estimaciones demasiado optimistas por ser el primer sprint | Media | Medio | Anotar en el tablero las horas reales de cada tarea | Reajustar las estimaciones en la planificación del sprint 2 |
| Conflictos al fusionar ramas en Git | Media | Medio | Una rama por tarea e integrar en `main` en cuanto se termina | Resolver los conflictos juntos en una sesión de trabajo |
| Ausencia de un miembro del equipo | Baja | Alto | Mantener el tablero actualizado para que el otro sepa en qué punto está cada tarea | Reasignar las tareas pendientes dando prioridad a la configuración y al login |

## 6. Permisos y autorizaciones necesarios

| Permiso o autorización | Para qué tarea | Quién lo concede | Estado (pendiente / solicitado / conseguido) |
|---|---|---|---|
| Acceso de los dos miembros como editores al proyecto de Firebase | T02 | Propietario del proyecto en la consola de Firebase | Conseguido |
| Acceso de la docente al tablero de GitHub Projects | Seguimiento de todas las tareas del sprint | El equipo (propietario del tablero) | Pendiente |

## 7. Comprobación final

| Comprobación | Sí / No |
|---|---|
| Todas las tareas del sprint tienen estimación en horas y persona asignada | Sí |
| Ninguna persona tiene más horas asignadas que su disponibilidad | Sí |
| Las tareas bloqueadas por un permiso están en la columna «Bloqueada» | Sí (no hay ninguna tarea bloqueada) |
| La docente tiene acceso al repositorio y al tablero | No (tiene acceso al repositorio; falta darle acceso al tablero) |
