-- FASE 7 - Seguridad
-- Ampliar la columna password para guardar hashes PBKDF2.
ALTER TABLE usuarios MODIFY password VARCHAR(255) NOT NULL;

-- Asegurar que el rol solo use valores claros para la aplicacion.
-- Roles esperados: ADMINISTRADOR y EMPLEADO.

-- Usuarios de ejemplo.
-- IMPORTANTE: crea usuarios desde la aplicacion Java para que la password se guarde hasheada.
-- Si ya existen passwords en texto plano, el sistema las migrara automaticamente al primer login correcto.
