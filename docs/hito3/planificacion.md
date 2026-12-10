# JuggerML — Planificación (Diagrama de Gantt)

![Diagrama de Gantt de JuggerML](gantt_planificacion.png)

**Leyenda**

| Elemento | Significado |
|---|---|
| Barra roja | Tarea del camino crítico |
| Barra azul | Tarea con holgura |
| Rombo azul | Hito |

<details>
<summary>Código Mermaid del diagrama</summary>

```mermaid
%%{init: {"themeVariables": {"excludeBkgColor": "rgba(139,148,158,0.15)"}}}%%
gantt
    title JuggerML - Planificación
    dateFormat YYYY-MM-DD
    axisFormat %d/%m
    tickInterval 1week
    weekday monday
    excludes weekends, 2026-12-25, 2027-01-01, 2027-01-06

    section Configuración
    T01 Repositorio y entorno (Daniel)            :crit, t01, 2026-12-17, 1d
    T02 Configurar Firebase (Daniel)              :crit, t02, 2026-12-18, 1d
    T03 Modelo de datos en Firestore (Daniel)     :crit, t03, 2026-12-21, 2d

    section Autenticación y perfil
    T06 Login y cierre de sesión (Abel)           :t06, 2026-12-18, 1d
    T04 Registro con fecha de nacimiento (Abel)   :t04, 2026-12-21, 2d
    T05 Registro con Google (Abel)                :t05, 2026-12-23, 1d
    T07 Pantalla de perfil (Daniel)               :crit, t07, 2027-01-05, 2d
    T08 Edición de perfil y roles (Daniel)        :crit, t08, 2027-01-08, 2d

    section Partidos
    T09 Formulario Crear partido (Daniel)         :crit, t09, 2026-12-23, 2d
    T10 Guardar partido en Firestore (Daniel)     :crit, t10, 2026-12-28, 2d
    T11 Listado de partidos próximos (Abel)       :t11, 2026-12-24, 2d
    T12 Ficha de detalle del partido (Abel)       :t12, 2026-12-29, 1d
    T13 Inscripción con control de plazas (Daniel):crit, t13, 2026-12-30, 2d
    T15 Editar partido propio (Abel)              :t15, 2026-12-30, 2d
    T14 Estados del botón Unirse (Daniel)         :crit, t14, 2027-01-04, 1d
    T16 Cancelar partido propio (Abel)            :t16, 2027-01-04, 1d

    section Pruebas e integración
    T17 Pruebas unitarias (Abel)                  :t17, 2027-01-05, 2d
    T18 Pruebas funcionales (Abel y Daniel)       :crit, t18, 2027-01-12, 1d
    T19 Integración de ramas en main (Daniel)     :crit, t19, 2027-01-13, 1d
    T20 Despliegue del APK (Daniel)               :t20, 2027-01-14, 1d

    section Documentación y defensa
    T21 Memoria del proyecto (Abel)               :t21, 2027-01-08, 2d
    T22 Manual de usuario (Abel)                  :t22, 2027-01-13, 1d
    T24 Presentación y guion (Abel)               :crit, t24, 2027-01-14, 2d
    T23 Manual técnico (Daniel)                   :t23, 2027-01-15, 1d
    T25 Ensayo de la defensa (Abel y Daniel)      :crit, t25, 2027-01-18, 1d

    section Hitos
    MVP probado                                   :milestone, m1, after t18, 0d
    Defensa                                       :milestone, m2, 2027-01-19, 0d
```

</details>
