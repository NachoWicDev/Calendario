# Proyecto: Calendario Web

**Versión:** 0.2 — Actualización de requisitos  
**Estado:** Diseño y planificación

## 1. Descripción del proyecto

Desarrollar una aplicación web de calendario inspirada en TimeBloc, combinando organización mediante bloques de tiempo, rutinas personalizables y calendarios personales y compartidos.

El proyecto tiene dos objetivos:
- Servir como proyecto de portafolio para demostrar conocimientos de desarrollo web.
- Crear una alternativa a TimeBloc para uso personal y de pareja, evitando depender de sus numerosas funciones de pago.

## 2. Tecnologías previstas

| Área | Tecnología |
|---|---|
| Backend | Java 21 + Spring Boot |
| Frontend | Angular + TypeScript |
| Base de datos | PostgreSQL |
| Persistencia | Spring Data JPA |
| Seguridad | Spring Security |
| Editor backend | IntelliJ IDEA (pendiente de instalar) |
| Editor frontend | Zed / VSCodium |

### Entorno Linux actual
- Sistema operativo: CachyOS + Hyprland + Sekaipop.
- Java 17 y Java 21 instalados.
- Java 17 configurado como predeterminado para Minecraft.
- Java 21 reservado para desarrollo.
- Node.js 26.14.0.
- npm 12.2.3.
- Zed 1.32.0, ejecutable mediante `zeditor`.
- Angular CLI pendiente de instalación.

## 3. Calendarios personales y compartidos

Existirán tres posibilidades de organización:

- Calendario personal del usuario.
- Calendario personal del colaborador.
- Calendario compartido entre ambos.

### Reglas
- Los calendarios personales son privados.
- Los calendarios compartidos permiten colaboración.
- Los usuarios autorizados pueden crear, modificar y eliminar eventos compartidos.
- La timeline muestra juntos los eventos de todos los calendarios a los que el usuario tiene acceso.
- Que los eventos aparezcan juntos no significa que sus datos o permisos se mezclen.
- Cada usuario podrá seleccionar qué calendarios visualizar.

## 4. Eventos y bloques de tiempo

Cada evento tendrá, como mínimo:
- Título.
- Descripción opcional.
- Fecha.
- Hora de inicio.
- Hora de finalización.
- Color.
- Emoji.
- Calendario al que pertenece.
- Usuario creador.

### Reglas
- Los bloques pueden solaparse.
- Se permite un máximo de tres bloques simultáneos en la timeline de cada usuario.
- El límite debe considerar los calendarios visibles y autorizados para ese usuario.
- La interfaz debe adaptarse a pantallas de teléfonos y computadoras.
- Cada bloque tendrá una barra de progreso que indique el tiempo transcurrido.

## 5. Rutinas

El sistema permitirá crear y guardar varias rutinas reutilizables.

Se contemplan dos modalidades:

**Rutinas semanales**
- Configurables por días de la semana.
- Ejemplo: rutina habitual de lunes a viernes y rutina diferente para fines de semana.

**Rutinas manuales**
- El usuario decide cuándo aplicarlas.
- Ejemplo: rutina especial de vacaciones.

### Relación entre rutinas y eventos

Los eventos generados por una rutina conservarán su relación con ella y con el bloque de rutina que los originó.

Los eventos no serán independientes de su rutina, de manera que el sistema pueda administrar su ciclo de vida cuando esta se desactive.

### Generación diaria de eventos

- Los eventos de las rutinas se generarán día a día.
- El sistema no creará de antemano todos los eventos de los días futuros.
- Cada día se generarán los eventos correspondientes a las rutinas que estén activas y cuya programación corresponda.
- Este mecanismo busca evitar la creación innecesaria de grandes cantidades de eventos futuros.

### Modificaciones individuales

- Los eventos generados podrán modificarse desde el calendario.
- Modificar una instancia afectará exclusivamente a ese día.
- La rutina original permanecerá intacta.
- Las demás instancias continuarán generándose normalmente.
- La interfaz avisará claramente que el cambio solamente afectará al evento seleccionado.

Ejemplo de aviso:

«Este evento pertenece a la rutina “Mañana habitual”. Los cambios que realices afectarán únicamente a este día. La configuración de la rutina y sus demás eventos permanecerán intactos».

Se contempla utilizar excepciones de recurrencia para registrar modificaciones o eliminaciones individuales sin alterar la definición original.

### Modificaciones generales

- La configuración de la rutina se administrará desde su propio menú.
- Los cambios generales no se realizarán desde el menú de eventos individuales.
- Desactivar una programación detendrá su aplicación.
- Desactivar una rutina detendrá sus futuras generaciones.
- Las modificaciones individuales de eventos no deberán alterar la plantilla original.

### Comportamiento al desactivar una rutina

Cuando el usuario desactive una rutina:

| Situación del evento | Comportamiento |
|---|---|
| Eventos de días anteriores | Se conservan como historial. |
| Eventos de hoy que ya finalizaron | Se conservan. |
| Eventos de hoy que ya comenzaron y siguen en curso | Se conservan hasta su finalización. |
| Eventos de hoy que todavía no comenzaron | Se eliminan. |
| Eventos de días futuros | No existen todavía, ya que la generación es diaria. |

La rutina deja de generar nuevos eventos mientras permanezca desactivada.

### Reactivación de rutinas

Al reactivar una rutina, el sistema volverá a generar los eventos correspondientes a su programación.

Queda pendiente definir cómo se comportará la generación cuando una rutina se reactive a mitad del día, especialmente respecto a las actividades que ya pasaron o están en curso.

## 6. Personalización visual

Funciones solicitadas:
- Emojis para identificar actividades.
- Colores personalizados para cada calendario.
- Colores individuales para cada bloque.
- Interfaz personalizable.
- Preferencias visuales independientes para cada usuario.
- Diseño responsive para celular y PC.

## 7. Notificaciones

### Alcance inicial

1. Notificación cuando comienza cada bloque.
2. Notificación cuando otro usuario modifica un calendario compartido.

### Reglas
- No enviar notificaciones por modificaciones realizadas por el propio usuario.
- Evitar saturar al usuario con avisos innecesarios.

Pendiente definir con mayor precisión qué modificaciones generan notificaciones y cómo se administran las preferencias.

## 8. Historial y retención de datos

Para controlar el crecimiento de la base de datos, se establecerá una política de retención automática de eventos históricos.

### Política inicial

- Los eventos históricos se conservarán durante 3 meses.
- Una vez superado ese período, los eventos vencidos podrán eliminarse automáticamente.
- La limpieza se realizará mediante una tarea programada en el backend con Spring Boot.
- El período de retención deberá ser configurable para poder modificarlo sin cambiar la lógica principal del sistema.

### Ampliación futura

Cuando se disponga de mayor capacidad de almacenamiento o infraestructura, se contempla aumentar el período de retención a 12 meses.

### Datos que deben conservarse

La limpieza del historial no deberá eliminar:
- Usuarios.
- Calendarios personales o compartidos.
- Definiciones de rutinas.
- Configuraciones y preferencias.
- Eventos futuros que existan legítimamente.
- Eventos que todavía estén en curso.

Las excepciones de rutinas y otros registros relacionados con eventos eliminados deberán limpiarse únicamente cuando ya no sean necesarios y no tengan dependencias.

### Exportación del historial

Se contempla permitir que el usuario exporte su historial antes de que los eventos sean eliminados automáticamente.

El formato y las opciones de exportación quedan pendientes de definir.

## 9. Decisiones pendientes

Los siguientes puntos todavía requieren definición:

### Calendarios y permisos
- Permisos detallados de los miembros de calendarios compartidos.
- Roles disponibles (propietario, editor, lector, etc.).
- Qué sucede cuando un evento compartido provoca un cuarto solapamiento en la timeline de otro usuario.

### Rutinas
- Comportamiento exacto cuando se modifica la configuración general de una rutina y ya existen eventos generados.
- Tratamiento de eventos modificados individualmente cuando cambia la rutina original.
- Comportamiento al reactivar una rutina a mitad del día.
- Qué sucede con las excepciones individuales cuando se elimina una rutina.

### Funcionamiento general
- Manejo de zonas horarias y cambios de horario.
- Reglas específicas de notificaciones.
- Diseño definitivo de las vistas diaria y semanal.
- Personalización de la interfaz y sus opciones.
- Estrategia de sincronización y actualización entre usuarios.
- Formatos y opciones de exportación del historial.

## 10. Plan de desarrollo propuesto

1. Diseño del modelo entidad-relación.
2. Configuración del entorno de desarrollo.
3. Creación del proyecto Spring Boot.
4. Configuración de PostgreSQL y JPA.
5. Usuarios, autenticación y permisos.
6. Calendarios personales y compartidos.
7. Eventos y validación de solapamientos.
8. Rutinas y excepciones.
9. Interfaz Angular y timeline.
10. Personalización visual y barra de progreso.
11. Notificaciones.
12. Sistema de retención y exportación del historial.
13. Responsive, PWA, pruebas y despliegue.

## 11. Forma de trabajo

- Avanzar en etapas pequeñas.
- Explicar las decisiones técnicas y arquitectónicas.
- Evitar copiar código sin entenderlo.
- Probar cada funcionalidad antes de continuar.
- No modificar configuraciones de Linux sin necesidad.
- Mantener este documento actualizado con las decisiones definitivas.
- Al terminar cada sesión, registrar los avances, archivos modificados y próximos pasos.

---

**Objetivo general:** construir un calendario flexible, visual, colaborativo y personalizable, que sea útil en el día a día y suficientemente sólido para presentarlo como proyecto de portafolio.
