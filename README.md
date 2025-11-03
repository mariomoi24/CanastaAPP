# Canasta Campesina — Flujo Operacional

Descripción: Documento técnico que explica el flujo operacional completo de la aplicación móvil Canasta Campesina, incluyendo autenticación, trabajo offline, creación de "Quedan" y sincronización con Odoo. Este README sirve como referencia para desarrolladores y QA.

## Tecnologías principales
- Kotlin, Java
- Gradle
- Room (Base de datos local)
- Retrofit / OkHttp (API hacia Odoo)
- Coroutines / Flow
- Hilt (DI)
- JWT para autenticación

## Objetivo
Proveer una aplicación móvil que funcione offline en campo y permita recopilar, validar y sincronizar registros de recepción de producto ("Quedanes") con un backend Odoo mediante JWT. El proceso debe ser robusto ante mala conectividad, asegurar integridad de datos y manejo claro de errores.

---

## 1. Inicio y Acceso Seguro (Login)
- Al iniciar la app se verifica si existe un Token JWT válido almacenado localmente.
    - Si existe y es válido: navegar directamente al Menú Principal.
    - Si no existe o es inválido/expirado: mostrar `AuthScreen` para ingreso de credenciales de Odoo (usuario, contraseña, base de datos).
- Login exitoso:
    - Se recibe Token JWT desde Odoo.
    - Almacenar Token de forma segura (preferible SharedPreferences encriptado o DataStore con cifrado).
    - Redirigir al Menú Principal.
- Errores de autenticación deben mostrar mensajes claros y no permitir avanzar.

---

## 2. Menú Principal y Preparación Offline
- Menú principal con tres funcionalidades claves:
    1. Crear Quedan (CreateQuedanScreen)
    2. Listar Quedanes (QuedanListScreen) — para sincronizar/gestionar pendientes
    3. Catálogos — gestión y actualización de datos maestros
- Sincronización de Datos Maestros (Catálogos):
    - Antes de salir al campo, el usuario debe pulsar "Actualizar" en Catálogos.
    - Esto descarga desde Odoo y persiste en Room: Productores, Productos, UoM, Entregas, Precios, etc.
    - Operación idempotente: sobrescribir/actualizar registros locales según timestamp o id.
    - Debe soportar reintentos, progreso y logging de errores de red.
- Resultado: toda la navegación de creación del Quedan se realiza con datos locales sin depender de conexión.

---

## 3. Flujo Crítico: Creación del "Quedan" (CreateQuedanScreen)
- El "Quedan" es el registro de recepción (cabecera + líneas).
- Cabecera del Quedan (seleccionado desde catálogos locales):
    - Productor (select)
    - Entrega / Ruta / Centro de acopio (select)
    - Fecha (por defecto la fecha actual, editable)
    - Otros metadatos (observaciones, responsable)
- Líneas del Quedan:
    - Una línea por tipo de producto entregado.
    - Campos por línea: Producto (select), Unidad de Medida (UoM), Cantidad, Precio Unitario.
    - Validaciones en UI: cantidades > 0, precio >= 0, campos obligatorios.
- Guardado Local ("Guardar Local"):
    - Validar campos obligatorios (guard clauses y mensajes de error).
    - Persistir Cabecera y Líneas en Room en una transacción local.
    - Estado inicial del quedan: `PENDING` (pendiente de sincronizar).
    - Registrar metadatos: localId, createdAt, updatedAt, odooId (nullable).
- La experiencia offline debe ser fluida: confirmación de guardado y posibilidad de editar antes de enviar.

---

## 4. Flujo de Sincronización (Del Móvil a Odoo)
- Pantalla `QuedanListScreen`:
    - Muestra todos los quedanes locales con estado `PENDING` o `FAILED`.
    - Permite abrir `QuedanDetailScreen` para editar antes del envío.
    - Botón "Enviar Registros a la BD" para iniciar sincronización en lote.
- Proceso de envío (push) — por cada quedan pendiente:
    1. Tomar el siguiente quedan en estado `PENDING`.
    2. Marcar como `IN_PROGRESS` localmente para evitar duplicados concurrentes.
    3. Realizar petición API a Odoo para crear la Cabecera del Quedan usando JWT.
        - Si la respuesta es exitosa: Odoo devuelve `odooId` del quedan.
        - Persistir `odooId` en la cabecera local.
    4. Enviar las Líneas del quedan una a una vinculadas al `odooId`.
        - Si todas las líneas se envían correctamente → marcar quedan como `SYNCED`.
        - En caso de error por datos (400/422): marcar como `FAILED` y adjuntar mensaje de error para que el usuario revise en `QuedanDetailScreen`.
        - En caso de fallo de autorización (401/403): notificar al usuario y forzar re-login (navegar a `AuthScreen`).
        - En caso de error transitorio (timeout, 5xx): reintentar con backoff; si excede reintentos permitidos, dejar en `PENDING` o `FAILED` según política.
    5. Continuar con el siguiente quedan.
- Estados locales recomendados:
    - `PENDING` — creado localmente, sin intentar enviar.
    - `IN_PROGRESS` — en proceso de envío.
    - `SYNCED` — enviado y confirmado por Odoo.
    - `FAILED` — enviado pero Odoo devolvió error de datos o validación.
- Reglas y buenas prácticas:
    - Envíos idempotentes: usar `localId`/UUID para evitar duplicados en servidor si la petición se reintenta.
    - Transaccionalidad: sólo marcar `SYNCED` si cabecera y todas las líneas se confirmaron.
    - Manejar expiración de JWT detectando 401 y provocando re-login antes de continuar.
    - Registrar logs y errores para diagnóstico (preferible con niveles y almacenamiento local para soporte).
    - Mostrar progreso al usuario y resumen final (n enviados, n fallidos).
    - Permitir reintento manual en `QuedanDetailScreen` tras la corrección.

---

## Consideraciones técnicas y de calidad
- Arquitectura: Clean Architecture (UI → ViewModel → UseCase → Repository → DataSource).
- Resultados y estados: usar `sealed class Result<T>` y `UiState<T>` con Coroutines/Flow.
- DB local: Room con DAOs para CabeceraQuedan y LineaQuedan; índices por estado y localId.
- Seguridad: almacenar JWT en DataStore encriptado y eliminar al logout.
- Concurrencia: evitar envíos concurrentes del mismo quedan (marcar `IN_PROGRESS`).
- Tests: unitarios para UseCases y DAOs; integrados para repositorios con fakes.
- Manejo de errores: mostrar mensajes amigables; documentar códigos Odoo esperados.

---

## Casos de error y respuestas esperadas
- 401 / 403: token inválido/expirado → forzar login.
- 400 / 422: datos inválidos → marcar `FAILED` y mostrar motivo para editar.
- 5xx / timeouts: reintento con backoff; si persiste, dejar como `PENDING` y notificar.
- Conflictos (duplicados): usar idempotencia y validar servidor para evitar duplicación.

---

## Resumen rápido (pasos usuario)
1. Abrir app → si JWT válido → Menú Principal; si no → Login.
2. Ir a Catálogos → pulsar "Actualizar" (descarga datos maestros a Room).
3. Crear Quedan en CreateQuedanScreen → llenar cabecera y líneas → "Guardar Local".
4. En campo sin conexión: guardar tantos quedanes como necesite.
5. Con conexión: en QuedanListScreen pulsar "Enviar Registros a la BD" → confirmar resultados; corregir errores en detalle y reintentar.

---
