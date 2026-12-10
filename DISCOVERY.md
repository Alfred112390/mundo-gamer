# MUNDO GAMER · Fase 1 — Descubrimiento

**Estado:** borrador para revisión del fundador. Entrevistas y pruebas pendientes.

**Marco:** SKILL MAESTRA MUNDO GAMER v1.3 y PROMPT MAESTRO DE INICIO v1.3.

En este documento, un **hecho** es un dato respaldado por una fuente u observación, una **decisión v1.3** es un acuerdo vigente y una **hipótesis** es una afirmación que requiere evidencia. Las propuestas de investigación quedan sujetas a revisión.

## 1\. Problema que busca resolver MUNDO GAMER

**Hipótesis de problema para jugadores.** Cuando quieren jugar durante un rato libre o retar a alguien, algunos jugadores en Colombia podrían tener dificultades para encontrar un juego atractivo, entenderlo, iniciar una partida y comparar un resultado con sus amigos en el mismo recorrido. Se investigará en qué paso aparece la fricción, con qué frecuencia y cómo la resuelven hoy.

**Hipótesis de problema para creadores.** Algunos desarrolladores independientes podrían tener dificultades para conseguir que jugadores descubran y prueben sus juegos web, y para encontrar un canal de publicación con requisitos y condiciones económicas comprensibles. Se contrastará con la experiencia de su último lanzamiento o intento de publicación.

**Decisión v1.3.** Colombia es el mercado inicial, con prioridad en la utilidad para jugadores y creadores y presupuesto inicial de COP $0. La plataforma comienza en web para PC y navegador móvil. Se evaluará una PWA antes de considerar Android nativo.

## 2\. Segmentos de jugadores candidatos en Colombia

La audiencia de producto abarca aproximadamente de 12 a 50 años. Los segmentos siguientes se definen por situaciones y hábitos de juego. Pueden solaparse y su tamaño se desconoce.

|Segmento candidato|Situación que se quiere investigar|
|-|-|
|Adultos jóvenes de 18 a 29 años que juegan casualmente y comparten juegos o resultados con amigos|Descubrir algo jugable desde un enlace y comparar resultados en momentos distintos.|
|Adultos de 30 a 50 años que juegan en pausas breves|Aprovechar el tiempo disponible con instrucciones y controles fáciles de entender.|
|Aficionados adultos a juegos independientes que usan PC o móvil|Descubrir juegos fuera de sus catálogos habituales y tener una razón para recomendar uno.|
|Adolescentes de 12 a 17 años que juegan con pares|Explorar retos entre conocidos en condiciones de privacidad y moderación adecuadas. Participación aplazada en la primera ronda.|

Durante el reclutamiento de adultos se buscará variedad de dispositivos y condiciones de conexión, y participantes fuera del círculo cercano. Antes de incorporar menores se deberán definir consentimiento, privacidad, moderación, reportes y protección del contacto. La v1.3 aplaza el chat abierto y la mensajería privada hasta contar con salvaguardas y capacidad de moderación.

## 3\. Investigación preliminar del mercado y preferencias

|Hecho documentado|Lectura para la investigación|
|-|-|
|En 2024, el 97,5 % de las personas que usaron internet en Colombia reportó acceso mediante celular. El denominador corresponde a usuarios de internet, según ENTIC Hogares.|Incluir el navegador móvil desde las primeras pruebas y comparar con PC. El dato mide acceso a internet. [DANE, ENTIC Hogares 2024, p. 18](https://www.dane.gov.co/files/operaciones/ENTIC/bol-ENTICHogares-2024.pdf#page=18)|
|IAB Colombia resume un estudio sectorial de Comscore que reporta adopción de juegos gratuitos y freemium en Colombia.|Preguntar por juegos que las personas eligieron, abandonaron o pagaron recientemente. El resumen sectorial sirve como contexto sobre preferencias y el interés por MUNDO GAMER se medirá en el piloto. [IAB Colombia, estudio de Comscore sobre gaming](https://www.iabcolombia.com/blog/un-estudio-de-comscore-analiza-como-las-marcas-colombianas-pueden-conectar-con-una-audiencia-gamer-en-expansion/)|
|Roblox documenta señales de descubrimiento como inicio de juego calificado, tiempo y días de juego. itch.io permite a vendedores definir su porcentaje de reparto con la plataforma.|Usar las referencias para formular preguntas sobre participación, retorno y claridad del reparto. Las métricas y políticas son propias de cada servicio. [Roblox Creator Hub](https://create.roblox.com/docs/discovery), [itch.io, pagos a creadores](https://itch.io/docs/creators/payments)|

**Vacíos locales.** Se desconoce qué géneros, duraciones y contextos de juego prefiere el segmento inicial, qué usa para descubrir juegos, cuánto tolera de carga o registro, y si prefiere compartir un enlace, competir o mejorar su propia marca. Se recogerán ejemplos de comportamiento reciente y se contrastarán con la observación del prototipo. Los resultados de esta muestra exploratoria se interpretarán en el contexto de las personas entrevistadas.

## 4\. Hipótesis del segmento inicial

**H1 — Segmento inicial propuesto.** Adultos de 18 a 29 años en Colombia que juegan casualmente desde el celular y que han compartido un juego, reto o resultado con conocidos podrían encontrar útil iniciar una partida breve desde un enlace y desafiar a un amigo después de jugar. Se prioriza este grupo para observar el recorrido web móvil y la invitación entre conocidos durante una primera ronda con adultos. El segmento requiere aprobación y evidencia.

**Comprobación.** Buscar episodios recientes de descubrimiento, abandono e invitación. Observar si la persona inicia el recorrido sin ayuda y entiende el reto. En el piloto jugable, observar si completa, reintenta, comparte una invitación aceptada o vuelve. Comparar con participantes de los otros segmentos adultos. Si predomina la mejora individual o un segmento alterno muestra una necesidad más clara, ajustar la hipótesis y repetir la prueba.

## 5\. Gancho para jugadores

**Hipótesis v1.3.** «Descubre. Juega. Reta a tus amigos». El ciclo propuesto es descubrir un juego curado, entenderlo rápidamente, completar una partida o reto corto, comparar un resultado verificable, invitar a un amigo y volver por un reto o para mejorar la marca.

**Decisión v1.3.** El MVP prueba un solo juego propio o autorizado que registre puntuaciones, con un reto y una clasificación asociados. El reto puede probarse de forma asincrónica. Su capacidad de motivar invitaciones y retorno está pendiente de prueba.

## 6\. Propuesta para creadores

**Decisión v1.3.** La propuesta estándar asigna **65 % al creador y 35 % a MUNDO GAMER** sobre los **ingresos netos distribuibles** atribuibles a su juego. La base es el dinero efectivamente recibido y atribuible al juego, menos deducciones directas definidas de antemano, como reembolsos, contracargos, impuestos o retenciones aplicables y comisiones de procesadores o redes publicitarias. Se excluyen costos generales arbitrarios y modificaciones retroactivas. Los patrocinios generales requieren una regla de atribución separada y transparente.

La publicación sin cuota inicial se plantea para una beta controlada, sujeta a revisión de derechos, procedencia, seguridad, contenido, tamaño, compatibilidad y capacidad técnica. El creador conserva su propiedad intelectual y concede una licencia limitada y no exclusiva con alcance, duración, retiro y responsabilidades por definir. La propuesta carece de garantías de publicación, audiencia e ingresos. Quedan pendientes umbral, calendario, método de pago, atribución, antifraude, tratamiento tributario y contratos.

**Hipótesis por probar.** Una propuesta transparente, con revisión clara y posibilidades de descubrimiento, podría motivar a un creador a presentar un juego web elegible. Se comprobará si puede explicar el reparto con sus propias palabras y si acepta un paso concreto, como compartir un enlace público de un juego sobre el que declara tener derechos.

## 7\. Guion para 10 entrevistas a jugadores

**Plan propuesto.** Realizar diez sesiones individuales. Reclutar seis adultos del segmento inicial y cuatro adultos de contraste, procurando dos de cada segmento adulto alterno. Aplicar el mismo guion para comparar respuestas. Reservar entre 20 y 30 minutos por sesión, incluidas las tareas del prototipo.

**Apertura.** Explicar el propósito, pedir consentimiento para tomar notas y aclarar que se evalúa el concepto. Registrar un código de participante, rango de edad, dispositivo, contexto y observaciones. Evitar grabaciones y datos identificables innecesarios. Mostrar el concepto después de las preguntas sobre experiencias pasadas.

1. Cuéntame la última vez que quisiste jugar algo. ¿Dónde estabas, con qué dispositivo y cuánto tiempo tenías?
2. ¿Cómo encontraste el juego? ¿Qué alternativas viste y qué te hizo elegirlo?
3. Llévame desde que lo abriste hasta que empezaste a jugar. ¿Qué pasos fueron fáciles y cuáles te frenaron?
4. Cuéntame la última vez que cerraste un juego antes de empezar o terminar. ¿Qué pasó y qué hiciste después?
5. ¿Qué juego abriste más de una vez recientemente? ¿Qué te hizo volver y en qué momento?
6. ¿Cuál fue la última vez que comparaste una puntuación o un logro? ¿Con quién y cómo supiste que era comparable?
7. ¿Cuándo fue la última vez que compartiste o recibiste un enlace a un juego? ¿Qué hizo cada persona después?
8. Al mirar este inicio, ¿qué esperas que ocurra? Busca algo que jugarías y muéstrame cómo empezarías.
9. Con este resultado simulado, ¿qué harías ahora? Si decidieras retar a alguien, muéstrame cómo y cuéntame qué recibiría.
10. ¿En qué situación real volverías a abrir este enlace, si alguna? ¿Qué usarías en su lugar si hoy quisieras jugar o retar a alguien?

**Registro.** Anotar el ejemplo concreto, fricciones, acciones espontáneas, ayuda requerida y citas autorizadas. Distinguir conducta observada de intención declarada y registrar casos que contradigan la hipótesis.

## 8\. Guion para 5 entrevistas a desarrolladores independientes

**Plan propuesto.** Realizar cinco sesiones individuales de aproximadamente 25 a 35 minutos con creadores independientes de Colombia, incluyendo personas con un juego web publicado y personas que intentan publicar o exportar su primer juego web. Pedir permiso para tomar notas y usar códigos. La conversación explora necesidades y condiciones de participación.

1. Muéstrame, si es público, tu último juego o prototipo. ¿Qué intentabas lograr y para quién lo hiciste?
2. Cuéntame cómo lo publicaste o intentaste publicarlo. ¿Qué canal elegiste, qué pasos seguiste y dónde hubo fricción?
3. ¿Cómo llegaron los primeros jugadores? ¿Qué pudiste observar sobre descubrimiento, partidas y retorno?
4. ¿Qué implicaría preparar un juego tuyo para navegador móvil y PC? ¿Cómo registrarías puntuaciones y qué esfuerzo exigiría mantener esa versión?
5. ¿Qué derechos sobre el juego y sus recursos puedes acreditar? ¿Qué necesitarías conocer sobre revisión, licencia, retiro y soporte antes de presentarlo?
6. ¿Cómo has comparado costos, comisiones o liquidaciones en otros canales? ¿Qué información usaste para decidir?
7. Tras leer la propuesta 65/35, explícamela con tus palabras. ¿Qué incluirías en la base distribuible y qué condiciones te faltan para evaluarla?
8. ¿Qué tendría que ocurrir para que consideraras presentar un juego a un piloto? Si ya tienes un enlace público elegible y deseas compartirlo, ¿cuál usarías y qué falta comprobar?

**Registro.** Anotar canal anterior, obstáculos, condiciones mínimas, comprensión del reparto, disponibilidad de un juego web y siguiente acción acordada. El enlace público constituye una señal de interés. La aprobación editorial, técnica y de derechos requiere revisión posterior.

## 9\. Prototipo inicial de baja fidelidad

**Propuesta.** Usar estas cinco tarjetas en papel o mostrar la tabla en pantalla. El facilitador cambia de tarjeta cuando la persona señala una acción. Usar un juego abstracto sin definir género, cámara ni historia. Las puntuaciones y la clasificación son datos simulados, y la invitación de prueba se representa en la sesión.

|Tarjeta|Contenido mínimo|Qué observar|
|-|-|-|
|Inicio|«Descubre. Juega. Reta a tus amigos», una tarjeta de juego y el botón «Ver juego».|Qué entiende, qué espera y si encuentra por dónde empezar.|
|Ficha|Objetivo en una frase, controles y botón «Jugar reto».|Si comprende el objetivo y qué información necesita para iniciar.|
|Partida simulada|Una acción, una meta visible y un indicador de progreso.|Si puede explicar qué haría para completar la partida.|
|Resultado|Puntuación de ejemplo, «Volver a jugar», «Ver clasificación» y «Retar a un amigo».|Primera acción elegida, interpretación del resultado e intención de repetir o compartir.|
|Clasificación e invitación|Ejemplo de posiciones del mismo reto, seudónimos ficticios y vista previa del enlace con acceso a la ficha.|Si entiende qué resultado compara y qué pasaría al abrir el enlace.|

**Tareas.** Pedir que encuentre algo para jugar, que indique cómo superaría el reto y que decida qué hacer con el resultado. Si elige invitar, mostrar la vista del destinatario y pedirle que explique cómo empezaría. Con los creadores, añadir una ficha de postulación simulada con enlace público, declaración de derechos y revisión pendiente. Registrar pasos, dudas y ayuda. El prototipo mide comprensión y facilidad de uso. La finalización, la aceptación efectiva de invitaciones y el retorno se medirán con un juego funcional en el piloto.

## 10\. Indicadores de interés, participación y retorno

|Indicador|Definición y momento|
|-|-|
|Comprensión e interés|En entrevistas, personas que explican el gancho con sus propias palabras y personas que eligen iniciar sin ayuda, sobre participantes que vieron el prototipo. Registrar las dos señales por separado.|
|Visita a inicio de partida|En el piloto, visitantes únicos que inician su primera partida, sobre visitantes únicos de la ficha.|
|Rebote temprano|Visitantes que salen de la ficha sin iniciar partida ni realizar otra acción prevista, sobre visitantes de la ficha. Registrar aparte las salidas tras iniciar y el punto de abandono.|
|Finalización inicial|Jugadores que completan el reto en su primera sesión, sobre quienes iniciaron una partida en su primera sesión.|
|Sesiones y juego entre amigos|Sesiones jugables por jugador en el periodo observado. Medir también los jugadores que completan el mismo reto que un amigo vinculado por invitación, sobre quienes tienen una invitación aceptada.|
|Invitaciones aceptadas|Invitaciones únicas que llevan a que un destinatario distinto inicie el reto, sobre invitaciones únicas emitidas. Definir la ventana de aceptación antes de medir.|
|Retorno D1 y D7|Jugadores de la cohorte de primer inicio que vuelven a iniciar una partida en el día calendario siguiente o en el séptimo día, respectivamente, sobre quienes iniciaron por primera vez y completaron la ventana de observación. Usar hora de Colombia.|
|Interés de creadores|Contar solicitudes, juegos enviados, aprobados y activos. En una beta posterior, observar continuidad de creadores activos en un periodo comparable.|

Reportar cantidades y denominadores por cohorte y dispositivo cuando la muestra lo permita. Establecer la línea base con el primer piloto y registrar sesiones moderadas y visitas espontáneas por separado. Las entrevistas permiten priorizar señales cualitativas. Las métricas de uso y retorno requieren actividad real y ventanas completas.

## 11\. Riesgos, hipótesis pendientes y decisiones por validar

|Riesgo o hipótesis pendiente|Evidencia que orientará la decisión|
|-|-|
|Muestra concentrada en amigos, estudiantes o una sola ciudad.|Reclutar por más de un canal, registrar el origen y buscar casos discrepantes antes de priorizar un segmento.|
|La gente entiende el mensaje, pero carece de una razón para jugar, invitar o volver.|Contrastar episodios recientes, acciones en el prototipo y comportamiento del piloto. Decidir si conviene iterar el descubrimiento, el reto o el incentivo de retorno.|
|La carga, los controles o el registro interrumpen la primera partida.|Observar dónde ocurre la fricción en móvil y PC. Definir el momento de registro y comprobarlo en el piloto.|
|El 65/35 se interpreta como un porcentaje sobre ingresos brutos o la oferta atrae poco interés sin audiencia.|Pedir que el creador explique el cálculo y observar si da un paso concreto. Ajustar la comunicación y evaluar el canal de captación conservando el reparto v1.3.|
|La clasificación se percibe como poco fiable, o el juego carece de derechos claros.|Definir en diseño qué hace comparable una puntuación y cómo se revisan derechos, procedencia y contenido antes de publicar.|
|El primer juego puede rendir mal en navegador.|Validar el género, la historia, la mecánica y la cámara. Mantener 2.5D ligero como opción provisional y 2D como alternativa según las pruebas. Godot queda como candidato sujeto a exportación web y rendimiento.|
|Incorporar menores elevaría las exigencias de privacidad y moderación.|Mantener la primera ronda con adultos y revisar las salvaguardas y la capacidad operativa antes de involucrar menores.|

**Decisiones técnicas v1.3.** Monolito modular con arquitectura hexagonal, Java 17, Spring Boot compatible con JDK 17, Maven con Maven Wrapper, PostgreSQL, Spring Data JPA, Spring Security, Thymeleaf, HTML, CSS, JavaScript responsive, Git y GitHub. La fase de descubrimiento trabaja con entrevistas y simulaciones.

**Criterio de salida.** Revisar las diez entrevistas a jugadores, las cinco a creadores y las observaciones del prototipo. Registrar evidencias a favor y en contra, priorizar una hipótesis con evidencia inicial o redefinirla, y someter la decisión al fundador antes de pasar a Diseño. El segmento, el gancho y la respuesta de creadores siguen pendientes de validación.
