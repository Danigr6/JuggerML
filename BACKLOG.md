# Product Backlog — JuggerML

**Proyecto Intermodular (0492) — 2º DAM · Sesión 7 · Práctica 3.1**

| Campo | Valor |
|---|---|
| **Equipo** | JuggerML (Daniel García Rodríguez, Abel Jaén Mora) |
| **Fecha** | 09/12/2026 |
| **Product Owner** | Abel Jaén Mora |
| **Acuerdos de trabajo y Definición de Hecho** | [Ver anexo al final de este documento](#anexo-acuerdos-de-trabajo-y-definición-de-hecho) |

---

## 1. Resumen del backlog

| ID | Historia (título breve) | Prioridad (MoSCoW) | Puntos | Origen (caso de uso / requisito) |
|---|---|---|---|---|
| HU-01 | Registro de cuenta | Must | 2 | Jugador: *Registrarse e iniciar sesión* · Pantalla *Acceso y Registro* |
| HU-02 | Inicio y cierre de sesión | Must | 2 | Jugador: *Registrarse e iniciar sesión* |
| HU-03 | Crear convocatoria de partido o entrenamiento | Must | 5 | CU-01 |
| HU-04 | Consultar listado de partidos próximos | Must | 5 | Jugador: *Consultar el mapa o listado de partidos y entrenamientos* |
| HU-05 | Inscribirse a un partido | Must | 5 | CU-02 (<<include>> *Validar disponibilidad de plazas*) |
| HU-06 | Modificar o cancelar un evento propio | Must | 3 | Organizador: *Modificar o cancelar eventos creados por él mismo* |
| HU-07 | Perfil de usuario con rol | Must | 3 | Alcance: *Autenticación y gestión de perfiles (jugador, capitán, entrenador)* |
| HU-08 | Elegir la ubicación del partido en un mapa | Should | 8 | CU-01 (<<extend>> *Añadir ubicación por mapa*) |
| HU-09 | Cancelar mi inscripción | Should | 2 | CU-02 (flujo alternativo 4b) |
| HU-10 | Gestionar los asistentes de mi partido | Should | 3 | Organizador: *Gestionar las solicitudes o asistencia de los jugadores* |
| HU-11 | Consultar reglamento y guía de iniciación | Should | 3 | Jugador: *Consultar la sección de tutoriales, normativa y guías* |
| HU-12 | Ajustes de la aplicación | Should | 3 | Pantalla *Ajustes* (Ficha de usabilidad) |
| HU-13 | Moderar usuarios y contenidos | Should | 5 | Administrador: *Gestionar usuarios y moderar perfiles o contenidos inapropiados* |
| HU-14 | Lista de espera en partidos completos | Could | 5 | CU-02 (flujo alternativo 4a) |
| HU-15 | Tutoriales de fabricación de armas | Could | 3 | Jugador: *Consultar la sección de tutoriales, normativa y guías de fabricación de armas* |
| HU-16 | Publicar clases particulares | Could | 5 | Entrenador: *Publicar y ofertar disponibilidad para clases particulares* |
| HU-17 | Reservar y pagar una clase particular | Could | 13 | Jugador: *Reservar y pagar clases particulares* (<<include>> *Procesar pago seguro*) |
| HU-18 | Gestión de ligas oficiales | Won't | — | Alcance: *Queda explícitamente fuera* |

---

## 2. Historias de usuario

### HU-01 — Registro de cuenta

**Como** jugador nuevo, **quiero** crear una cuenta con mi correo y contraseña o con mi cuenta de Google **para** poder usar las funciones de la aplicación.

**Criterios de aceptación:**
- **Dado que** estoy en la pantalla de registro, **cuando** introduzco un correo válido, una contraseña de al menos 6 caracteres y una fecha de nacimiento y pulso "Registrar cuenta", **entonces** se crea la cuenta y entro en la pantalla principal.
- **Dado que** introduzco un correo que ya está registrado, **cuando** pulso "Registrar cuenta", **entonces** se muestra un mensaje de error y no se crea una cuenta duplicada.
- **Dado que** la fecha de nacimiento indica que tengo menos de 14 años, **cuando** intento registrarme, **entonces** el registro se bloquea y se informa del motivo (RGPD/LOPDGDD).
- **Dado que** tengo una cuenta de Google en el dispositivo, **cuando** pulso "Registrar cuenta con Google", **entonces** la cuenta se crea con los datos de Google sin pedir contraseña.

**Prioridad:** Must · **Puntos:** 2 · **Origen:** Jugador: *Registrarse e iniciar sesión* / Pantalla *Acceso y Registro*

---

### HU-02 — Inicio y cierre de sesión

**Como** usuario registrado, **quiero** iniciar y cerrar sesión **para** acceder a mi cuenta de forma segura desde mi móvil.

**Criterios de aceptación:**
- **Dado que** tengo una cuenta, **cuando** introduzco correo y contraseña correctos y pulso "Iniciar sesión", **entonces** accedo a la pantalla principal.
- **Dado que** dejo algún campo vacío o las credenciales son incorrectas, **cuando** pulso "Iniciar sesión", **entonces** se muestra un mensaje de error claro y sigo en la pantalla de login.
- **Dado que** he iniciado sesión, **cuando** pulso "Cerrar sesión", **entonces** vuelvo a la pantalla de login y no puedo volver atrás a pantallas privadas.

**Prioridad:** Must · **Puntos:** 2 · **Origen:** Jugador: *Registrarse e iniciar sesión*

---

### HU-03 — Crear convocatoria de partido o entrenamiento

**Como** organizador o capitán, **quiero** publicar un partido o entrenamiento indicando fecha, hora, tipo, plazas y lugar **para** que otros jugadores de mi zona puedan unirse.

**Criterios de aceptación:**
- **Dado que** he iniciado sesión, **cuando** relleno todos los campos obligatorios y pulso "Publicar partido", **entonces** el partido se guarda y aparece en el listado de partidos para el resto de usuarios.
- **Dado que** introduzco una fecha pasada o un número de plazas menor o igual que 0, **cuando** intento publicar, **entonces** el botón se desactiva y se marcan los campos erróneos.
- **Dado que** se pierde la conexión al publicar, **cuando** falla el guardado, **entonces** se muestra un aviso y puedo reintentar sin perder los datos del formulario.
- **Dado que** el partido se ha publicado, **cuando** consulto sus asistentes, **entonces** aparezco como organizador y primer asistente.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** CU-01

---

### HU-04 — Consultar listado de partidos próximos

**Como** jugador, **quiero** ver un listado de los partidos y entrenamientos próximos de mi zona **para** encontrar fácilmente con quién jugar.

**Criterios de aceptación:**
- **Dado que** he iniciado sesión, **cuando** abro la sección de partidos, **entonces** veo los partidos publicados y no cancelados, ordenados por fecha, con lugar y plazas libres.
- **Dado que** se están cargando los datos, **cuando** abro el listado, **entonces** se muestra un indicador de carga.
- **Dado que** pulso sobre un partido, **cuando** se abre su ficha, **entonces** veo fecha, hora, lugar, organizador y plazas libres.
- **Dado que** no hay partidos próximos, **cuando** abro el listado, **entonces** se muestra un mensaje que me invita a crear uno.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** Jugador: *Consultar el mapa o listado de partidos y entrenamientos disponibles*

---

### HU-05 — Inscribirse a un partido

**Como** jugador, **quiero** unirme a un partido convocado por otro usuario **para** reservar mi plaza en el encuentro.

**Criterios de aceptación:**
- **Dado que** el partido tiene plazas libres, **cuando** pulso "Unirse al partido", **entonces** me añado a la lista de asistentes, el contador de plazas se actualiza y aparece un aviso de confirmación.
- **Dado que** el partido está completo, **cuando** abro su ficha, **entonces** el botón "Unirse" aparece deshabilitado.
- **Dado que** otro usuario ocupa la última plaza a la vez que yo, **cuando** confirmo mi inscripción, **entonces** se me informa de que la plaza ya no está disponible y la vista se actualiza.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** CU-02 (<<include>> *Validar disponibilidad de plazas*)

---

### HU-06 — Modificar o cancelar un evento propio

**Como** organizador, **quiero** editar o cancelar un partido que he creado **para** mantener la información al día si cambian los planes.

**Criterios de aceptación:**
- **Dado que** soy el creador del partido, **cuando** cambio la fecha, la hora o las plazas y guardo, **entonces** los cambios se ven en el listado y en la ficha del partido.
- **Dado que** soy el creador del partido, **cuando** pulso "Cancelar partido" y confirmo, **entonces** el partido deja de aparecer en el listado de partidos disponibles.
- **Dado que** no soy el creador del partido, **cuando** abro su ficha, **entonces** no veo las opciones de editar ni de cancelar.
- **Dado que** intento reducir las plazas por debajo del número de inscritos, **cuando** guardo, **entonces** se muestra un error y no se aplica el cambio.

**Prioridad:** Must · **Puntos:** 3 · **Origen:** Organizador: *Modificar o cancelar eventos creados por él mismo*

---

### HU-07 — Perfil de usuario con rol

**Como** usuario, **quiero** tener un perfil con mis datos y mi rol (jugador, capitán o entrenador) **para** que los demás sepan quién soy y qué puedo hacer en la aplicación.

**Criterios de aceptación:**
- **Dado que** he iniciado sesión, **cuando** abro mi perfil, **entonces** veo mi nombre, correo, rol y los partidos a los que estoy apuntado.
- **Dado que** edito mi nombre o mi rol, **cuando** guardo los cambios, **entonces** se actualizan en la nube y se ven la próxima vez que inicie sesión.
- **Dado que** mi rol es "jugador", **cuando** navego por la aplicación, **entonces** no veo las opciones exclusivas de entrenador (publicar clases).

**Prioridad:** Must · **Puntos:** 3 · **Origen:** Alcance: *Sistema de autenticación y gestión de perfiles de usuario (roles de jugador, capitán o entrenador)*

---

### HU-08 — Elegir la ubicación del partido en un mapa

**Como** organizador, **quiero** marcar en un mapa el campo o parque donde se juega **para** que los jugadores sepan exactamente dónde ir.

**Criterios de aceptación:**
- **Dado que** estoy creando un partido, **cuando** pulso "Elegir ubicación", **entonces** se abre un mapa en el que puedo colocar un marcador.
- **Dado que** el mapa no consigue geolocalizar la zona, **cuando** ocurre el fallo, **entonces** puedo escribir la dirección como texto.
- **Dado que** un partido tiene ubicación, **cuando** un jugador abre su ficha, **entonces** ve el marcador en el mapa con su descripción accesible para TalkBack.

**Prioridad:** Should · **Puntos:** 8 · **Origen:** CU-01 (<<extend>> *Añadir ubicación por mapa (Google Maps API)*)

---

### HU-09 — Cancelar mi inscripción

**Como** jugador inscrito, **quiero** darme de baja de un partido **para** dejar mi plaza libre si no puedo asistir.

**Criterios de aceptación:**
- **Dado que** ya estoy inscrito, **cuando** abro la ficha del partido, **entonces** veo el botón "Cancelar inscripción" en lugar de "Unirse".
- **Dado que** pulso "Cancelar inscripción" y confirmo, **cuando** se procesa, **entonces** salgo de la lista de asistentes y el contador de plazas libres aumenta en 1.

**Prioridad:** Should · **Puntos:** 2 · **Origen:** CU-02 (flujo alternativo 4b)

---

### HU-10 — Gestionar los asistentes de mi partido

**Como** organizador, **quiero** ver y gestionar la lista de jugadores apuntados a mi partido **para** controlar quién asiste.

**Criterios de aceptación:**
- **Dado que** soy el organizador, **cuando** abro la ficha de mi partido, **entonces** veo la lista de asistentes con su nombre y rol.
- **Dado que** soy el organizador, **cuando** retiro a un jugador de la lista y confirmo, **entonces** el jugador deja de figurar como asistente y se libera su plaza.
- **Dado que** el partido es privado, **cuando** un jugador solicita unirse, **entonces** la solicitud me aparece pendiente para aceptarla o rechazarla.

**Prioridad:** Should · **Puntos:** 3 · **Origen:** Organizador: *Gestionar las solicitudes o asistencia de los jugadores apuntados a su partido*

---

### HU-11 — Consultar reglamento y guía de iniciación

**Como** jugador principiante, **quiero** consultar el reglamento oficial y una guía de iniciación **para** aprender a jugar correctamente.

**Criterios de aceptación:**
- **Dado que** estoy en el menú principal, **cuando** pulso "Reglamento", **entonces** veo la normativa organizada por apartados.
- **Dado que** estoy leyendo el reglamento, **cuando** pulso un apartado, **entonces** se despliega su contenido con texto legible que respeta el tamaño de fuente del sistema.
- **Dado que** no tengo conexión, **cuando** abro el reglamento ya consultado antes, **entonces** puedo seguir leyéndolo.

**Prioridad:** Should · **Puntos:** 3 · **Origen:** Jugador: *Consultar la sección de tutoriales, normativa y guías*

---

### HU-12 — Ajustes de la aplicación

**Como** usuario, **quiero** una pantalla de ajustes donde consultar mi información personal y cambiar el aspecto de la aplicación **para** adaptarla a mis preferencias.

**Criterios de aceptación:**
- **Dado que** estoy en la pantalla principal, **cuando** pulso "Ajustes", **entonces** se abre la pantalla de ajustes con mi información personal.
- **Dado que** estoy en ajustes, **cuando** cambio entre tema claro y oscuro, **entonces** el cambio se aplica al momento y se mantiene al volver a abrir la aplicación.
- **Dado que** estoy en ajustes, **cuando** pulso "Salir ajustes", **entonces** vuelvo a la pantalla principal.

**Prioridad:** Should · **Puntos:** 3 · **Origen:** Pantalla *Ajustes* (Ficha de usabilidad y diseño de pantallas)

---

### HU-13 — Moderar usuarios y contenidos

**Como** administrador del sistema, **quiero** revisar y bloquear perfiles o partidos inapropiados **para** mantener una comunidad segura.

**Criterios de aceptación:**
- **Dado que** tengo rol de administrador, **cuando** accedo al panel de moderación, **entonces** veo los perfiles y partidos que se han denunciado.
- **Dado que** bloqueo a un usuario, **cuando** ese usuario intenta iniciar sesión, **entonces** se le impide el acceso con un mensaje informativo.
- **Dado que** elimino un partido inapropiado, **cuando** los jugadores consultan el listado, **entonces** el partido ya no aparece.

**Prioridad:** Should · **Puntos:** 5 · **Origen:** Administrador: *Gestionar usuarios y moderar perfiles o contenidos inapropiados*

---

### HU-14 — Lista de espera en partidos completos

**Como** jugador, **quiero** apuntarme a una lista de espera cuando un partido está completo **para** conseguir plaza si alguien se da de baja.

**Criterios de aceptación:**
- **Dado que** el partido está completo, **cuando** abro su ficha, **entonces** veo el botón "Entrar en lista de espera".
- **Dado que** estoy primero en la lista de espera, **cuando** un asistente cancela su inscripción, **entonces** paso automáticamente a la lista de asistentes.
- **Dado que** estoy en la lista de espera, **cuando** consulto la ficha del partido, **entonces** veo en qué posición estoy.

**Prioridad:** Could · **Puntos:** 5 · **Origen:** CU-02 (flujo alternativo 4a)

---

### HU-15 — Tutoriales de fabricación de armas

**Como** jugador, **quiero** ver guías y vídeos para fabricar las armas (pompfen) de Jugger **para** construir mi propio equipamiento de forma segura.

**Criterios de aceptación:**
- **Dado que** estoy en la sección de recursos, **cuando** pulso "Fabricación de armas", **entonces** veo la lista de tutoriales por tipo de arma.
- **Dado que** abro un tutorial, **cuando** se carga, **entonces** veo los materiales necesarios, los pasos y el vídeo asociado.

**Prioridad:** Could · **Puntos:** 3 · **Origen:** Jugador: *Consultar la sección de tutoriales, normativa y guías de fabricación de armas*

---

### HU-16 — Publicar clases particulares

**Como** entrenador, **quiero** publicar mi disponibilidad para dar clases particulares **para** que los jugadores puedan reservar sesiones conmigo.

**Criterios de aceptación:**
- **Dado que** mi rol es "entrenador", **cuando** creo una clase con fecha, hora, precio y plazas, **entonces** la clase aparece en el listado de clases disponibles.
- **Dado que** ya he publicado una clase, **cuando** la edito o la elimino, **entonces** los cambios se ven en el listado.
- **Dado que** no tengo rol de entrenador, **cuando** navego por la aplicación, **entonces** no veo la opción de publicar clases.

**Prioridad:** Could · **Puntos:** 5 · **Origen:** Entrenador: *Publicar y ofertar disponibilidad para clases particulares o sesiones técnicas*

---

### HU-17 — Reservar y pagar una clase particular

**Como** jugador, **quiero** reservar y pagar una clase con un entrenador desde la aplicación **para** mejorar mi técnica sin gestiones externas.

**Criterios de aceptación:**
- **Dado que** una clase tiene plazas libres, **cuando** la reservo y completo el pago, **entonces** la reserva queda confirmada y aparece en mi perfil.
- **Dado que** el pago es rechazado, **cuando** termina el proceso de pago, **entonces** no se crea la reserva y se muestra el motivo.
- **Dado que** soy el entrenador de la clase, **cuando** un jugador la reserva, **entonces** la reserva aparece en mi lista de reservas.

**Prioridad:** Could · **Puntos:** 13 · **Origen:** Jugador: *Reservar y pagar clases particulares* (<<include>> *Procesar pago seguro (Stripe)*) / Entrenador: *Gestionar las reservas y cobros de sus clases*

---

### HU-18 — Gestión de ligas oficiales

**Como** organizador de competiciones, **quiero** gestionar ligas oficiales con clasificación automática **para** coordinar temporadas completas de Jugger.

**Criterios de aceptación:**
- **Dado que** se crea una liga con varios equipos, **cuando** se registran los resultados, **entonces** la clasificación se recalcula automáticamente.
- **Dado que** termina la temporada, **cuando** se cierra la liga, **entonces** queda guardado el histórico de resultados.

**Prioridad:** Won't (en esta versión) · **Puntos:** — · **Origen:** Alcance: *Queda explícitamente fuera — gestión automatizada de ligas nacionales oficiales*

---

## 3. Registro de la estimación (Planning Poker)

Anotar solo las historias en las que hubo una diferencia grande entre estimaciones.

| ID | Estimaciones iniciales | Estimación final | Qué se descubrió en la discusión |
|---|---|---|---|
| HU-03 | Abel: 5 · Daniel: 8 | 5 | Cada uno estimó un alcance distinto. Daniel incluía la ubicación en el mapa y avisó de que será la primera vez que guardemos datos en Firestore. Abel solo contaba el formulario y el guardado. Acordamos que el mapa va en su propia historia (HU-08) y, gracias al aviso de Daniel, que en HU-03 se deja definida la estructura de la colección de partidos para reutilizarla en el resto de historias. |
| HU-04 | Abel: 5 · Daniel: 8 | 5 | Daniel tuvo en cuenta trabajo que no estaba en los criterios iniciales: los estados de carga y de lista vacía y la ficha de detalle. Los añadimos como criterios de aceptación. Como el modelo de datos ya se crea en HU-03, los dos vimos que la historia cabía en 5 puntos. |

---

## 4. Historias divididas

| Épica o historia original | Se divide en |
|---|---|
| Registrarse e iniciar sesión en la aplicación | HU-01 Registro de cuenta · HU-02 Inicio y cierre de sesión |
| CU-01 Crear convocatoria de partido / entrenamiento | HU-03 Crear convocatoria · HU-08 Elegir la ubicación en un mapa |
| CU-02 Inscribirse a un partido existente | HU-05 Inscribirse · HU-09 Cancelar mi inscripción · HU-14 Lista de espera |
| Gestionar partidos propios (Organizador) | HU-06 Modificar o cancelar un evento propio · HU-10 Gestionar asistentes |
| Consultar tutoriales, normativa y guías | HU-11 Reglamento y guía de iniciación · HU-15 Tutoriales de fabricación de armas |
| Clases particulares (Entrenador y Jugador) | HU-16 Publicar clases particulares · HU-17 Reservar y pagar una clase |

---

## 5. Comprobación INVEST

| Criterio | ¿Se cumple en todas las historias? | Historias que hay que revisar |
|---|---|---|
| **Independiente** | Parcialmente | HU-05, HU-06, HU-09, HU-10 y HU-14 necesitan que existan partidos (HU-03). HU-17 depende de HU-16. |
| **Negociable** | Sí | — |
| **Valiosa** | Sí | — |
| **Estimable** | Parcialmente | HU-08 y HU-17 dependen de servicios externos (Google Maps API y pasarela de pago) que el equipo todavía no ha usado. |
| **Pequeña** | No | HU-17 (13 puntos) no cabe en un sprint: conviene dividirla en "Reservar clase" y "Pagar clase". |
| **Comprobable** | Sí | — |

---

## Anexo. Acuerdos de trabajo y Definición de Hecho

### Acuerdos de trabajo

1. **Sprints de 2 semanas.** Al empezar cada sprint elegimos juntos las historias del backlog según su prioridad y nuestra capacidad.
2. **Seguimiento semanal.** Hacemos una revisión corta (en clase o por videollamada) en la que cada uno cuenta qué ha hecho, qué va a hacer y si está bloqueado.
3. **Comunicación.** Usamos un grupo de WhatsApp para el día a día y respondemos en menos de 24 horas en días lectivos.
4. **Reparto de tareas.** Cada historia tiene un responsable; quien la coge la marca como "En progreso" para no duplicar trabajo.
5. **Control de versiones.** Rama `main` estable; cada historia se desarrolla en su propia rama (`feature/HU-XX-nombre`) y se integra mediante merge request revisada por el otro miembro.
6. **Commits.** Mensajes en castellano que indiquen la historia: `HU-03: valida fecha y plazas al crear partido`.
7. **Estimación.** Estimamos con Planning Poker en puntos de Fibonacci; si las estimaciones difieren mucho, lo hablamos y volvemos a votar.
8. **Roles.** Abel Jaén Mora es el Product Owner: mantiene el backlog ordenado, decide las prioridades y acepta las historias terminadas. Tanto Abel como Daniel desarrollan.
9. **Desacuerdos.** Si no llegamos a un acuerdo, decide el Product Owner (Abel) en las cuestiones de producto y se consulta a la profesora en las técnicas.

### Definición de Hecho (DoD)

Una historia se considera **Hecha** cuando cumple todo lo siguiente:

- [ ] Cumple todos sus criterios de aceptación y el Product Owner la ha aceptado.
- [ ] El código compila sin errores y está integrado en `main`.
- [ ] El otro miembro del equipo ha revisado el código.
- [ ] Se ha probado en el emulador y en al menos un móvil Android real sin cierres inesperados.
- [ ] Los datos se guardan y leen correctamente en Firebase (cuando la historia usa datos).
- [ ] Los textos visibles están en `strings.xml` y no escritos directamente en el código.
- [ ] Cumple el checklist de accesibilidad del Hito 2: `contentDescription` en iconos, áreas táctiles de 48×48 dp, tamaños de texto en `sp` y contraste suficiente.
- [ ] Los errores (campos vacíos, fallo de red) muestran un mensaje claro al usuario.
- [ ] El estado de la historia está actualizado en el backlog.
